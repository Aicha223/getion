package sn.edu.isep.dbe.p6.GestionScolaire.Dto;
import java.time.LocalDateTime;

public record ErrorRepons (Integer status, String message, LocalDateTime timestamp){
}
