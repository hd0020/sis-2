/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pojos;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author diego
 */
@Entity
@Table(name = "lineasrecibo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Lineasrecibo.findAll", query = "SELECT l FROM Lineasrecibo l"),
    @NamedQuery(name = "Lineasrecibo.findById", query = "SELECT l FROM Lineasrecibo l WHERE l.id = :id"),
    @NamedQuery(name = "Lineasrecibo.findByConcepto", query = "SELECT l FROM Lineasrecibo l WHERE l.concepto = :concepto"),
    @NamedQuery(name = "Lineasrecibo.findBySubconcepto", query = "SELECT l FROM Lineasrecibo l WHERE l.subconcepto = :subconcepto"),
    @NamedQuery(name = "Lineasrecibo.findByBaseImponible", query = "SELECT l FROM Lineasrecibo l WHERE l.baseImponible = :baseImponible"),
    @NamedQuery(name = "Lineasrecibo.findByPorcentajeIVA", query = "SELECT l FROM Lineasrecibo l WHERE l.porcentajeIVA = :porcentajeIVA"),
    @NamedQuery(name = "Lineasrecibo.findByImporteiva", query = "SELECT l FROM Lineasrecibo l WHERE l.importeiva = :importeiva"),
    @NamedQuery(name = "Lineasrecibo.findByKgincluidos", query = "SELECT l FROM Lineasrecibo l WHERE l.kgincluidos = :kgincluidos"),
    @NamedQuery(name = "Lineasrecibo.findByBonificacion", query = "SELECT l FROM Lineasrecibo l WHERE l.bonificacion = :bonificacion"),
    @NamedQuery(name = "Lineasrecibo.findByImporteBonificacion", query = "SELECT l FROM Lineasrecibo l WHERE l.importeBonificacion = :importeBonificacion")})
public class Lineasrecibo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "concepto")
    private String concepto;
    @Column(name = "subconcepto")
    private String subconcepto;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "baseImponible")
    private Double baseImponible;
    @Column(name = "porcentajeIVA")
    private Double porcentajeIVA;
    @Column(name = "importeiva")
    private Double importeiva;
    @Column(name = "kgincluidos")
    private Double kgincluidos;
    @Column(name = "bonificacion")
    private Double bonificacion;
    @Column(name = "importeBonificacion")
    private Double importeBonificacion;
    @JoinColumn(name = "idRecibo", referencedColumnName = "numeroRecibo")
    @ManyToOne
    private Recibos idRecibo;

    public Lineasrecibo() {
    }

    public Lineasrecibo(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getSubconcepto() {
        return subconcepto;
    }

    public void setSubconcepto(String subconcepto) {
        this.subconcepto = subconcepto;
    }

    public Double getBaseImponible() {
        return baseImponible;
    }

    public void setBaseImponible(Double baseImponible) {
        this.baseImponible = baseImponible;
    }

    public Double getPorcentajeIVA() {
        return porcentajeIVA;
    }

    public void setPorcentajeIVA(Double porcentajeIVA) {
        this.porcentajeIVA = porcentajeIVA;
    }

    public Double getImporteiva() {
        return importeiva;
    }

    public void setImporteiva(Double importeiva) {
        this.importeiva = importeiva;
    }

    public Double getKgincluidos() {
        return kgincluidos;
    }

    public void setKgincluidos(Double kgincluidos) {
        this.kgincluidos = kgincluidos;
    }

    public Double getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(Double bonificacion) {
        this.bonificacion = bonificacion;
    }

    public Double getImporteBonificacion() {
        return importeBonificacion;
    }

    public void setImporteBonificacion(Double importeBonificacion) {
        this.importeBonificacion = importeBonificacion;
    }

    public Recibos getIdRecibo() {
        return idRecibo;
    }

    public void setIdRecibo(Recibos idRecibo) {
        this.idRecibo = idRecibo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Lineasrecibo)) {
            return false;
        }
        Lineasrecibo other = (Lineasrecibo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pojos.Lineasrecibo[ id=" + id + " ]";
    }
    
}
