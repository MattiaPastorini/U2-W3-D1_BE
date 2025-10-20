package mattiapastorini.U2_W3_D1_BE.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import mattiapastorini.Gestione_viaggi_aziendali.Enum.StatoViaggio;

import java.time.LocalDate;

@Entity
@Table(name = "Viaggi")
@Getter
@Setter
@ToString
public class Viaggio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String destinazione;
    @Column(nullable = false)
    private LocalDate dataViaggio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoViaggio statoViaggio;

    public Viaggio() {
    }

    public Viaggio(String destinazione, LocalDate dataViaggio, StatoViaggio statoViaggio) {
        this.destinazione = destinazione;
        this.dataViaggio = dataViaggio;
        this.statoViaggio = statoViaggio;
    }
}
