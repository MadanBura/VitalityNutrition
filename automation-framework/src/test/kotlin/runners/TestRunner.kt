package runners

import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder
import org.junit.platform.launcher.core.LauncherFactory
import org.junit.platform.launcher.listeners.SummaryGeneratingListener
import java.io.PrintWriter

object TestRunner {
    @JvmStatic
    fun main(args: Array<String>) {
        val request = LauncherDiscoveryRequestBuilder.request()
            .selectors()
            .build()

        val launcher = LauncherFactory.create()
        val listener = SummaryGeneratingListener()
        launcher.registerTestExecutionListeners(listener)
        launcher.execute(request)

        val summary = listener.summary
        summary.printTo(PrintWriter(System.out))
        System.exit(if (summary.failures.isEmpty()) 0 else 1)
    }
}
