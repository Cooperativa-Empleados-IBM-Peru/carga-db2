package ibm.coope;

import lombok.Data;

/**
 * One line of the personal-data file (datsoc.txt). Property names follow the columns of
 * COOPESOCIOSTEMPPERSONAL; the position of each field in the file is the contract with the sender.
 * cargafamiliar and nhijos are INTEGER columns: they are kept as the raw text here and converted
 * (non numeric -> NULL) when the staging row is inserted.
 */
@Data
public class CoopeSocioPersonal {
    private String codempleado;
    private String tipodocid;
    private String docidnro;
    private String apellidopat;
    private String apellidomat;
    private String nombres;
    private String direccion;
    private String distrito;
    private String provincia;
    private String departamento;
    private String ubicacion;
    private String emailempleado2;
    private String celular;
    private String nacionalidad;
    private String ciudad;
    private String nombreconyuge;
    private String dniconyuge;
    private String estadocivil;
    private String cargafamiliar;
    private String profesion;
    private String nhijos;

    public CoopeSocioPersonal() {
    }

    public CoopeSocioPersonal(String[] parts) {
        if (parts != null && parts.length >= 21) {
            this.codempleado = parts[0];
            this.tipodocid = parts[1];
            this.docidnro = parts[2];
            this.apellidopat = parts[3];
            this.apellidomat = parts[4];
            this.nombres = parts[5];
            this.direccion = parts[6];
            this.distrito = parts[7];
            this.provincia = parts[8];
            this.departamento = parts[9];
            this.ubicacion = parts[10];
            this.emailempleado2 = parts[11];
            this.celular = parts[12];
            this.nacionalidad = parts[13];
            this.ciudad = parts[14];
            this.nombreconyuge = parts[15];
            this.dniconyuge = parts[16];
            this.estadocivil = parts[17];
            this.cargafamiliar = parts[18];
            this.profesion = parts[19];
            this.nhijos = parts[20];
        }
    }
}
