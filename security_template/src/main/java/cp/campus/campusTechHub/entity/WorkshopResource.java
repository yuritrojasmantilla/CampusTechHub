package cp.campus.campusTechHub.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "WorkshopResources")
@Entity
public class WorkshopResource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String title;

    @Column (nullable = false, length = 255)
    private String resourceUrl;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "workshop_id", nullable = false)
    private Workshop workshop;

    public WorkshopResource(String title, String resourceUrl, Workshop workshop) {
        this.title = title;
        this.resourceUrl = resourceUrl;
        this.workshop = workshop;
    }
}
