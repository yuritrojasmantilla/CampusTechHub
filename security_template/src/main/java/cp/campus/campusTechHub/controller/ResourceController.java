package cp.campus.campusTechHub.controller;


import cp.campus.campusTechHub.dto.*;
import cp.campus.campusTechHub.entity.WorkshopStatus;
import cp.campus.campusTechHub.service.WorkshopResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Resource",
        description = "Registration, cancellation, and history of resource")
public class ResourceController {

    private final WorkshopResourceService workshopResourceService;

    public ResourceController(WorkshopResourceService workshopResourceService) {
        this.workshopResourceService = workshopResourceService;
    }

    @PostMapping("/workshops/{workshopId}/resources")
        @Operation(summary = "Agregar material de apoyo a un taller",
            description = "Create a resource")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Resource created"),
            @ApiResponse(responseCode = "401", description = "Authentication required"),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "404", description = "User or workshop not found"),
            @ApiResponse(responseCode = "409", description = "Enrollment rule violated")
    })
    public ResponseEntity<ResourceResponse> create(
            @PathVariable("workshopId") Long workshopId,
            @Valid @RequestBody ResourceRequest request) {
        ResourceResponse result = workshopResourceService.addResource(workshopId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/workshops/{workshopId}/resources")
    @Operation(summary = "Listar materiales de un taller" , description = "R")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "List of resources"
            )
    })
    public ResponseEntity<List<ResourceResponse>> findAll(@PathVariable("workshopId") Long workshopId){
        return ResponseEntity.ok(workshopResourceService.getResourcesByWorkshop(workshopId));
    }


}
