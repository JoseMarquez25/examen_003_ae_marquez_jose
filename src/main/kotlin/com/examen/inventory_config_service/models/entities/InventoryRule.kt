import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
data class InventoryRule(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    val description: String? = null,

    @Column("is_active")
    var isActive: Boolean = true,

    @Column("updated_by", nullable = false)
    var updatedBy: String,

    @Column("created_at")
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column("updated_at")
    var updatedAt: LocalDateTime = LocalDateTime.now()
)
