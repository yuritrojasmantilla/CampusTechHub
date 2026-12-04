package cp.campus.campusTechHub.controller;

import cp.campus.campusTechHub.dto.EnrollmentResponse;
import cp.campus.campusTechHub.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Enrollments", description = "Registration, cancellation, and history of workshop enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/workshops/{workshopId}/enrollments")
    @Operation(summary = "List active workshop enrollments",
            description = "Returns active enrollments for the specified workshop")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Enrollments returned"),
            @ApiResponse(responseCode = "404", description = "Workshop not found")
    })
    public ResponseEntity<List<EnrollmentResponse>> listActiveByWorkshop(@PathVariable("workshopId") Long workshopId) {
        return ResponseEntity.ok(enrollmentService.listActiveByWorkshop(workshopId));
    }

    @GetMapping("/enrollments/my")
    @Operation(summary = "List my enrollments",
            description = "Returns the authenticated user's enrollments")
    public ResponseEntity<Void> listMyEnrollments() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @PostMapping("/workshops/{workshopId}/enroll")
    @Operation(summary = "Enroll in a workshop",
            description = "Registers the authenticated user in a workshop")
    public ResponseEntity<Void> enroll(@PathVariable("workshopId") Long workshopId) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @DeleteMapping("/workshops/{workshopId}/enroll")
    @Operation(summary = "Cancel an enrollment",
            description = "Cancels the authenticated user's workshop enrollment")
    public ResponseEntity<Void> cancel(@PathVariable("workshopId") Long workshopId) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}


