import os
import json
import urllib.request
import ssl
from reportlab.lib.pagesizes import letter
from reportlab.lib import colors
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, PageBreak, Image
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.pdfgen import canvas

class NumberedCanvas(canvas.Canvas):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, **kwargs)
        self._saved_page_states = []

    def showPage(self):
        self._saved_page_states.append(dict(self.__dict__))
        self._startPage()

    def save(self):
        num_pages = len(self._saved_page_states)
        for state in self._saved_page_states:
            self.__dict__.update(state)
            self.draw_page_number(num_pages)
            super().showPage()
        super().save()

    def draw_page_number(self, page_count):
        if self._pageNumber == 1:
            return  # Skip cover page
        self.saveState()
        self.setFont("Helvetica", 9)
        self.setFillColor(colors.HexColor("#6D7B6C"))
        
        # Header
        self.drawString(54, 750, "NutriMind AI - Interactive User Manual & Visual Guide")
        self.setStrokeColor(colors.HexColor("#E2E8F0"))
        self.setLineWidth(0.5)
        self.line(54, 742, 558, 742)
        
        # Footer
        page_text = f"Page {self._pageNumber} of {page_count}"
        self.drawRightString(558, 40, page_text)
        self.drawString(54, 40, "Confidential - Evaluator Review Copy")
        self.line(54, 52, 558, 52)
        self.restoreState()

def download_screenshots():
    # Load screens JSON relative to this script
    script_dir = os.path.dirname(os.path.abspath(__file__))
    json_path = os.path.join(script_dir, "screens_registry.json")
    if not os.path.exists(json_path):
        print(f"Screens JSON registry not found at: {json_path}")
        return []
    
    with open(json_path, 'r') as f:
        data = json.load(f)
    
    screens = data.get("screens", [])
    images_dir = os.path.join(script_dir, "images")
    
    # Clean up existing files to force clean download of high-definition versions
    if os.path.exists(images_dir):
        import shutil
        try:
            shutil.rmtree(images_dir)
        except Exception as e:
            print(f"Failed to clear images directory: {e}")
    os.makedirs(images_dir, exist_ok=True)
    
    # Configure unverified SSL context globally to bypass cert errors
    ssl._create_default_https_context = ssl._create_unverified_context
    
    local_screens = []
    for screen in screens:
        title = screen.get("title", "Untitled Screen")
        download_url = screen.get("screenshot", {}).get("downloadUrl")
        
        if download_url:
            # Append =s0 to fetch original high-resolution image
            if "googleusercontent.com" in download_url and not download_url.endswith("=s0"):
                download_url += "=s0"
                
            slug = title.lower().replace(" ", "_").replace("&", "and")
            filename = os.path.join(images_dir, f"{slug}.png")
            local_screens.append({
                "title": title,
                "file": filename,
                "width": screen.get("width"),
                "height": screen.get("height")
            })
            
            if not os.path.exists(filename):
                try:
                    print(f"Downloading {title} screenshot...")
                    urllib.request.urlretrieve(download_url, filename)
                except Exception as e:
                    print(f"Failed to download {title}: {e}")
                    # Fallback to empty list or keep it
    return local_screens


def create_user_manual(filename, local_screens):
    doc = SimpleDocTemplate(
        filename,
        pagesize=letter,
        rightMargin=54,
        leftMargin=54,
        topMargin=72,
        bottomMargin=72
    )

    styles = getSampleStyleSheet()
    
    # Colors
    primary_color = colors.HexColor("#006E2F")
    secondary_color = colors.HexColor("#006591")
    dark_neutral = colors.HexColor("#0B1C30")
    light_neutral = colors.HexColor("#F8F9FF")
    
    title_style = ParagraphStyle(
        'CoverTitle',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=28,
        leading=34,
        textColor=primary_color,
        spaceAfter=15
    )
    
    subtitle_style = ParagraphStyle(
        'CoverSubtitle',
        parent=styles['Normal'],
        fontName='Helvetica',
        fontSize=16,
        leading=20,
        textColor=secondary_color,
        spaceAfter=40
    )
    
    meta_style = ParagraphStyle(
        'CoverMeta',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=10,
        leading=14,
        textColor=colors.HexColor("#4A5568")
    )
    
    h1_style = ParagraphStyle(
        'Heading1',
        parent=styles['Heading1'],
        fontName='Helvetica-Bold',
        fontSize=18,
        leading=22,
        textColor=primary_color,
        spaceBefore=22,
        spaceAfter=12,
        keepWithNext=True
    )

    h2_style = ParagraphStyle(
        'Heading2',
        parent=styles['Heading2'],
        fontName='Helvetica-Bold',
        fontSize=13,
        leading=16,
        textColor=secondary_color,
        spaceBefore=16,
        spaceAfter=8,
        keepWithNext=True
    )
    
    body_style = ParagraphStyle(
        'Body',
        parent=styles['BodyText'],
        fontName='Helvetica',
        fontSize=9,
        leading=12.5,
        textColor=dark_neutral,
        spaceAfter=8
    )
    
    code_style = ParagraphStyle(
        'CodeStyle',
        parent=styles['Normal'],
        fontName='Courier',
        fontSize=8.5,
        leading=10,
        textColor=colors.HexColor("#2D3748"),
        backColor=colors.HexColor("#EDF2F7"),
        borderColor=colors.HexColor("#E2E8F0"),
        borderWidth=0.5,
        borderPadding=6,
        spaceAfter=10
    )

    story = []

    # ------------------ COVER PAGE ------------------
    story.append(Spacer(1, 140))
    story.append(Paragraph("NutriMind AI Manual", title_style))
    story.append(Paragraph("Visual User Manual & Interactive Screen Guide", subtitle_style))
    story.append(Spacer(1, 20))
    
    divider = Table([[""]], colWidths=[504])
    divider.setStyle(TableStyle([
        ('LINEABOVE', (0,0), (-1,-1), 2.5, primary_color),
        ('BOTTOMPADDING', (0,0), (-1,-1), 0),
        ('TOPPADDING', (0,0), (-1,-1), 0),
    ]))
    story.append(divider)
    story.append(Spacer(1, 40))
    
    meta_text = """
    <b>Document Type:</b> Interactive Figma Screen Guide & Manual<br/>
    <b>Version:</b> 1.0.1<br/>
    <b>Date:</b> June 7, 2026<br/>
    <b>Author:</b> Product UI/UX and Quality Assurance Team<br/>
    <b>Target Audience:</b> End Users, QA Testers, Product Owners, and Academic Evaluators
    """
    story.append(Paragraph(meta_text, meta_style))
    story.append(PageBreak())

    # ------------------ SECTION 1: OVERVIEW ------------------
    story.append(Paragraph("1. Application Overview", h1_style))
    story.append(Paragraph(
        "NutriMind AI is an enterprise-grade nutrition tracker built on Android (Jetpack Compose) "
        "and Spring Boot (PostgreSQL). It delivers an AI-driven, clinical allergen-aware dashboard "
        "that calculates BMR metrics and scales nutrition logging values cleanly.",
        body_style
    ))
    story.append(Spacer(1, 10))

    # ------------------ SECTION 2: SCREEN NAVIGATION WORKFLOW ------------------
    story.append(Paragraph("2. System Screen Navigation Map", h1_style))
    story.append(Paragraph(
        "The following diagram illustrates how all screens are organized and navigate within the app workflow:",
        body_style
    ))
    
    navigation_map = """
                     ┌────────────────────────┐
                     │  1. Login / Register   │
                     └───────────┬────────────┘
                                 │
                                 ▼
                     ┌────────────────────────┐
                     │ 2. User Profile/Metrics│ ◄───┐
                     └───────────┬────────────┘     │
                                 │                  │ Recalculate
                                 ▼                  │ Targets
                     ┌────────────────────────┐     │
                     │  3. Calorie & Macro    ├─────┘
                     │       Calculator       │
                     └───────────┬────────────┘
                                 │
                                 ▼
                     ┌────────────────────────┐
   ┌────────────────►│   4. Home Dashboard    │◄────────────────┐
   │                 └──────┬──────────┬──────┘                 │
   │                        │          │                        │
   │ Navigate               │          │ Navigate               │ Review &
   │                        ▼          ▼                        │ Consult
┌──┴─────────────────┐    ┌─┴──────────┴─┐    ┌─────────────────┴──┐
│5. Diet Progress    │    │6. Water      │    │7. Coach Portal     │
│   Tracking         │    │   Tracker    │    │   Integration      │
└────────────────────┘    └──────────────┘    └────────────────────┘
   ▲                                                            ▲
   │ Navigate                                          Navigate │
┌──┴─────────────────┐    ┌──────────────┐    ┌─────────────────┴──┐
│8. Nutrition        │    │9. Meal       │    │10. Recipe          │
│   Analytics        │    │   Calendar   │    │    Recommendations │
└────────────────────┘    └──────┬───────┘    └─────────┬──────────┘
                                 │                      │
                                 ▼                      ▼
                          ┌──────┴───────┐    ┌─────────┴──────────┐
                          │11. Grocery   │    │12. Health/Allergy  │
                          │    List      │    │    Alerts (Modal)  │
                          └──────────────┘    └────────────────────┘
    """
    story.append(Paragraph(navigation_map.replace(" ", "&nbsp;").replace("\n", "<br/>"), code_style))
    story.append(PageBreak())

    # ------------------ SECTION 3: VISUAL WALKTHROUGHS ------------------
    story.append(Paragraph("3. Interactive Screen Guide & Walkthroughs", h1_style))
    story.append(Paragraph(
        "This section features screenshots exported directly from Stitch alongside detailed functional analysis of every screen.",
        body_style
    ))
    
    # Detail mapping of screens metadata
    screens_meta = {
        "Home Dashboard": {
            "purpose": "Displays current calorie metrics, progress rings, and macro distributions.",
            "actions": "Tap logs to edit, click '+' to search and log, navigate to calendar or dietitian portal.",
            "validation": "Local display values synchronized with REST backend.",
            "errors": "Network loss surfaces a top bar banner alert."
        },
        "User Profile & Metrics": {
            "purpose": "Set demographics, biological sex, activity level, and targets.",
            "actions": "Edit inputs and click 'Save Metrics' to recalculate goals.",
            "validation": "Height and Weight must be positive numbers; age must be an integer.",
            "errors": "Non-positive inputs display red highlight errors."
        },
        "Calorie & Macro Calculator": {
            "purpose": "Estimates user BMR and targets.",
            "actions": "Choose deficit or surplus targets to adjust calculated target limits.",
            "validation": "None.",
            "errors": "Calculations fail gracefully if profile metrics are invalid."
        },
        "Meal Planning Calendar": {
            "purpose": "Schedule breakfast, lunch, and dinner logs.",
            "actions": "Browse past and future dates to review calorie targets history.",
            "validation": "Limit scheduling to a maximum range of 2 years in the future.",
            "errors": "Dates exceeding the scheduling limit display bad request status errors."
        },
        "Grocery List Generation": {
            "purpose": "Consolidate pantry ingredients required for scheduled recipes.",
            "actions": "Check off ingredients, share list, filter items.",
            "validation": "Consolidation automatically groups duplicates.",
            "errors": "None."
        },
        "Health & Allergy Alerts": {
            "purpose": "Safety intercept warning dialog matching food ingredients with user allergens.",
            "actions": "Acknowledge warning modal or block action entirely.",
            "validation": "Triggered automatically when food contains profile allergens.",
            "errors": "Blocks action and displays custom warning dialog."
        },
        "Diet Progress Tracking": {
            "purpose": "Graphic chart tracking weight loss and calorie compliance over time.",
            "actions": "Select 7-day, 30-day, or 90-day chart filters.",
            "validation": "None.",
            "errors": "Empty chart states display when no log records exist."
        },
        "Recipe Recommendations": {
            "purpose": "Show AI-suggested dietitian recipes complying with medical profiles.",
            "actions": "Select a recipe, browse cooking instructions, and log.",
            "validation": "Filters out allergen recipes matching user restrictions.",
            "errors": "None."
        },
        "Nutrition Tracking Analytics": {
            "purpose": "Review granular intake charts for macro and micronutrients.",
            "actions": "Filter metrics by macro categories.",
            "validation": "None.",
            "errors": "None."
        },
        "Water Intake Tracker": {
            "purpose": "Quick-log hydration entries to match daily target goals.",
            "actions": "Click glass sizes (+250ml, +500ml) to log water.",
            "validation": "Daily volumes scaled inside database logs.",
            "errors": "None."
        },
        "Coach Portal Integration": {
            "purpose": "Review comments, diets, and metabolic advice from certified dietitians.",
            "actions": "Acknowledge dietitian suggestions, toggle connection statuses.",
            "validation": "Write actions restricted based on user connection consent permissions.",
            "errors": "None."
        }
    }
    
    for screen in local_screens:
        title = screen["title"]
        meta = screens_meta.get(title, {
            "purpose": "User dashboard screen.",
            "actions": "Navigate, click items.",
            "validation": "None.",
            "errors": "None."
        })
        
        # Heading
        story.append(Paragraph(title, h2_style))
        
        # Columns: Left is Screenshot, Right is parameters Table
        img_path = screen["file"]
        
        # Scale image to fit neatly on page side while maintaining aspect ratio
        img_flow = Paragraph("<i>Image not available</i>", body_style)
        if os.path.exists(img_path):
            try:
                width_val = float(screen.get("width") or 390)
                height_val = float(screen.get("height") or 1200)
                aspect = height_val / width_val
            except Exception:
                aspect = 3.0
            
            calc_width = 160
            calc_height = calc_width * aspect
            if calc_height > 420:
                calc_height = 420
                calc_width = calc_height / aspect
            
            img_flow = Image(img_path, width=calc_width, height=calc_height)
            
        desc_table_data = [
            [Paragraph("<b>Purpose:</b><br/>" + meta["purpose"], body_style)],
            [Paragraph("<b>User Actions:</b><br/>" + meta["actions"], body_style)],
            [Paragraph("<b>Validation:</b><br/>" + meta["validation"], body_style)],
            [Paragraph("<b>Error Handling:</b><br/>" + meta["errors"], body_style)]
        ]
        
        desc_table = Table(desc_table_data, colWidths=[314])
        desc_table.setStyle(TableStyle([
            ('BACKGROUND', (0,0), (-1,-1), light_neutral),
            ('ALIGN', (0,0), (-1,-1), 'LEFT'),
            ('GRID', (0,0), (-1,-1), 0.5, colors.HexColor("#CBD5E1")),
            ('TOPPADDING', (0,0), (-1,-1), 8),
            ('BOTTOMPADDING', (0,0), (-1,-1), 8),
        ]))
        
        # Combined Screen Layout Table
        layout_data = [[img_flow, desc_table]]
        layout_table = Table(layout_data, colWidths=[180, 324])
        layout_table.setStyle(TableStyle([
            ('VALIGN', (0,0), (-1,-1), 'TOP'),
            ('RIGHTPADDING', (0,0), (0,0), 10),
            ('LEFTPADDING', (1,0), (1,0), 10),
        ]))
        
        story.append(layout_table)
        story.append(Spacer(1, 25))
        story.append(PageBreak())

    # ------------------ SECTION 4: ERROR HANDLING & FAQs ------------------
    story.append(Paragraph("4. FAQ & Troubleshooting", h1_style))
    story.append(Paragraph(
        "<b>Q: Why is my log action blocked?</b><br/>"
        "A: The application includes a safety interceptor. If a food item contains allergens matching your profile (e.g., Peanuts or Gluten), the action is blocked immediately to prevent health issues.",
        body_style
    ))
    story.append(Spacer(1, 10))
    story.append(Paragraph(
        "<b>Q: How do I sync my data?</b><br/>"
        "A: Data is synced in real-time. If you go offline, fallbacks save logs to Room Database locally and synchronize them immediately once internet connection is restored.",
        body_style
    ))

    doc.build(story, canvasmaker=NumberedCanvas)

if __name__ == "__main__":
    print("Downloading Figma screenshots...")
    local_screens = download_screenshots()
    print("Compiling PDF document...")
    script_dir = os.path.dirname(os.path.abspath(__file__))
    output_pdf = os.path.join(script_dir, "UserManual.pdf")
    create_user_manual(output_pdf, local_screens)
    print(f"{output_pdf} successfully compiled with UI screenshots!")
