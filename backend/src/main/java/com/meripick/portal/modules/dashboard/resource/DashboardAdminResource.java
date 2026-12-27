package com.meripick.portal.modules.dashboard.resource;

import com.meripick.portal.common.constant.PermissionConstants;
import com.meripick.portal.modules.auth.security.RequirePermission;

import com.meripick.portal.common.dto.ApiResponse;
import com.meripick.portal.modules.dashboard.service.DashboardService;
import io.smallrye.common.annotation.RunOnVirtualThread;
import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.util.Map;

@Path("/api/v1/admin/dashboard")
@Produces(MediaType.APPLICATION_JSON)
@RunOnVirtualThread
@RequirePermission(PermissionConstants.BACKEND_ACCESS)
public class DashboardAdminResource {

    private final DashboardService dashboardService;

    @Inject
    public DashboardAdminResource(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GET public ApiResponse<Map<String, Object>> root(@QueryParam("days") @DefaultValue("30") int days) { return ApiResponse.ok(dashboardService.getStats(days)); }
    @GET @Path("/stats") public ApiResponse<Map<String, Object>> stats(@QueryParam("days") @DefaultValue("30") int days) { return ApiResponse.ok(dashboardService.getStats(days)); }
}
