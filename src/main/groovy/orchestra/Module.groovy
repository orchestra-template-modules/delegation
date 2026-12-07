package orchestra


import ir.moke.orchestra.api.IModule
import org.slf4j.Logger
import org.slf4j.LoggerFactory

class Module implements IModule {
    private static final Logger logger = LoggerFactory.getLogger(Module)

    @Override
    void start() {
        logger.info("Module delegation Started")
    }

    @Override
    void stop() {
        logger.info("Call module destroy method")
    }
}
