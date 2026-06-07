package utils

import org.junit.jupiter.api.extension.ExtensionContext
import org.junit.jupiter.api.extension.TestTemplateInvocationContext
import org.junit.jupiter.api.extension.TestTemplateInvocationContextProvider
import java.util.stream.Stream

class RetryExtension : TestTemplateInvocationContextProvider {
    override fun supportsTestTemplate(context: ExtensionContext): Boolean = true

    override fun provideTestTemplateInvocationContexts(context: ExtensionContext): Stream<TestTemplateInvocationContext> {
        return Stream.of(SimpleInvocationContext(context))
    }

    private class SimpleInvocationContext(private val context: ExtensionContext) : TestTemplateInvocationContext {
        override fun getDisplayName(invocationIndex: Int): String = context.displayName
    }
}
