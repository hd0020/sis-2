/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pojos;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author diego
 */
@Entity
@Table(name = "recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Recibos.findAll", query = "SELECT r FROM Recibos r"),
    @NamedQuery(name = "Recibos.findByNumeroRecibo", query = "SELECT r FROM Recibos r WHERE r.numeroRecibo = :numeroRecibo"),
    @NamedQuery(name = "Recibos.findByNifContribuyente", query = "SELECT r FROM Recibos r WHERE r.nifContribuyente = :nifContribuyente"),
    @NamedQuery(name = "Recibos.findByDireccionCompleta", query = "SELECT r FROM Recibos r WHERE r.direccionCompleta = :direccionCompleta"),
    @NamedQuery(name = "Recibos.findByNombre", query = "SELECT r FROM Recibos r WHERE r.nombre = :nombre"),
    @NamedQuery(name = "Recibos.findByApellidos", query = "SELECT r FROM Recibos r WHERE r.apellidos = :apellidos"),
    @NamedQuery(name = "Recibos.findByFechaRecibo", query = "SELECT r FROM Recibos r WHERE r.fechaRecibo = :fechaRecibo"),
    @NamedQuery(name = "Recibos.findByKgGenerados", query = "SELECT r FROM Recibos r WHERE r.kgGenerados = :kgGenerados"),
    @NamedQuery(name = "Recibos.findByFechaPadron", query = "SELECT r FROM Recibos r WHERE r.fechaPadron = :fechaPadron"),
    @NamedQuery(name = "Recibos.findByTotalBaseImponible", query = "SELECT r FROM Recibos r WHERE r.totalBaseImponible = :totalBaseImponible"),
    @NamedQuery(name = "Recibos.findByTotalIVA", query = "SELECT r FROM Recibos r WHERE r.totalIVA = :totalIVA"),
    @NamedQuery(name = "Recibos.findByTotalRecibo", query = "SELECT r FROM Recibos r WHERE r.totalRecibo = :totalRecibo"),
    @NamedQuery(name = "Recibos.findByIban", query = "SELECT r FROM Recibos r WHERE r.iban = :iban"),
    @NamedQuery(name = "Recibos.findByEmail", query = "SELECT r FROM Recibos r WHERE r.email = :email"),
    @NamedQuery(name = "Recibos.findByExencion", query = "SELECT r FROM Recibos r WHERE r.exencion = :exencion")})
public class Recibos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "numeroRecibo")
    private Integer numeroRecibo;
    @Column(name = "nifContribuyente")
    private String nifContribuyente;
    @Column(name = "direccionCompleta")
    private String direccionCompleta;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellidos")
    private String apellidos;
    @Column(name = "fechaRecibo")
    @Temporal(TemporalType.DATE)
    private Date fechaRecibo;
    @Column(name = "kgGenerados")
    private Integer kgGenerados;
    @Column(name = "fechaPadron")
    @Temporal(TemporalType.DATE)
    private Date fechaPadron;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "totalBaseImponible")
    private Double totalBaseImponible;
    @Column(name = "totalIVA")
    private Double totalIVA;
    @Column(name = "totalRecibo")
    private Double totalRecibo;
    @Column(name = "IBAN")
    private String iban;
    @Column(name = "email")
    private String email;
    @Column(name = "exencion")
    private String exencion;
    @JoinColumn(name = "idContribuyente", referencedColumnName = "idContribuyente")
    @ManyToOne
    private Contribuyente idContribuyente;
    @OneToMany(mappedBy = "idRecibo")
    private Collection<Lineasrecibo> lineasreciboCollection;

    public Recibos() {
    }

    public Recibos(Integer numeroRecibo) {
        this.numeroRecibo = numeroRecibo;
    }

    public Integer getNumeroRecibo() {
        return numeroRecibo;
    }

    public void setNumeroRecibo(Integer numeroRecibo) {
        this.numeroRecibo = numeroRecibo;
    }

    public String getNifContribuyente() {
        return nifContribuyente;
    }

    public void setNifContribuyente(String nifContribuyente) {
        this.nifContribuyente = nifContribuyente;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Date getFechaRecibo() {
        return fechaRecibo;
    }

    public void setFechaRecibo(Date fechaRecibo) {
        this.fechaRecibo = fechaRecibo;
    }

    public Integer getKgGenerados() {
        return kgGenerados;
    }

    public void setKgGenerados(Integer kgGenerados) {
        this.kgGenerados = kgGenerados;
    }

    public Date getFechaPadron() {
        return fechaPadron;
    }

    public void setFechaPadron(Date fechaPadron) {
        this.fechaPadron = fechaPadron;
    }

    public Double getTotalBaseImponible() {
        return totalBaseImponible;
    }

    public void setTotalBaseImponible(Double totalBaseImponible) {
        this.totalBaseImponible = totalBaseImponible;
    }

    public Double getTotalIVA() {
        return totalIVA;
    }

    public void setTotalIVA(Double totalIVA) {
        this.totalIVA = totalIVA;
    }

    public Double getTotalRecibo() {
        return totalRecibo;
    }

    public void setTotalRecibo(Double totalRecibo) {
        this.totalRecibo = totalRecibo;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getExencion() {
        return exencion;
    }

    public void setExencion(String exencion) {
        this.exencion = exencion;
    }

    public Contribuyente getIdContribuyente() {
        return idContribuyente;
    }

    public void setIdContribuyente(Contribuyente idContribuyente) {
        this.idContribuyente = idContribuyente;
    }

    @XmlTransient
    public Collection<Lineasrecibo> getLineasreciboCollection() {
        return lineasreciboCollection;
    }

    public void setLineasreciboCollection(Collection<Lineasrecibo> lineasreciboCollection) {
        this.lineasreciboCollection = lineasreciboCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numeroRecibo != null ? numeroRecibo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Recibos)) {
            return false;
        }
        Recibos other = (Recibos) object;
        if ((this.numeroRecibo == null && other.numeroRecibo != null) || (this.numeroRecibo != null && !this.numeroRecibo.equals(other.numeroRecibo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pojos.Recibos[ numeroRecibo=" + numeroRecibo + " ]";
    }
    
}
