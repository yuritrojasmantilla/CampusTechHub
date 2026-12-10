package cp.campus.campusTechHub.controller;

import cp.campus.campusTechHub.dto.ResourceRequest;
import cp.campus.campusTechHub.dto.ResourceResponse;
import cp.campus.campusTechHub.service.WorkshopResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workshops/{workshopId}/resources")
@Tag(name = "WorkshopResources", description = "Workshop catalog and management")
public class WorkshopResourceController {
    private final WorkshopResourceService workshopResourceService;

    public WorkshopResourceController(WorkshopResourceService workshopResourceService) {
        this.workshopResourceService = workshopResourceService;
    }


    @PostMapping
    @Operation(summary = "Agregar material de apoyo a un taller")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Material creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "403", description = "Solo un ADMIN puede agregar materiales"),
            @ApiResponse(responseCode = "404", description = "Taller no encontrado"),
            @ApiResponse(responseCode = "409", description = "El taller está cancelado")
    })
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResourceResponse> addResource(@PathVariable Long workshopId,
                                                        @Valid @RequestBody ResourceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workshopResourceService.addResource(workshopId, request));
    }

    @GetMapping
    @Operation(summary = "Listar materiales de un taller")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de materiales"),
            @ApiResponse(responseCode = "404", description = "Taller no encontrado")
    })
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<ResourceResponse>> getResources(@PathVariable Long workshopId) {
        return ResponseEntity.ok(workshopResourceService.getResourcesByWorkshop(workshopId));
    }
}
