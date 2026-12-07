package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class DelegationResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(DelegationResources)

    @Path("/delegation")
    static void delegation() {
        logger.info("Service delegation called")
    }
}
