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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.persistence.Transient;

/**
 *
 * @author diego
 */
@Entity
@Table(name = "contribuyente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Contribuyente.findAll", query = "SELECT c FROM Contribuyente c"),
    @NamedQuery(name = "Contribuyente.findByIdContribuyente", query = "SELECT c FROM Contribuyente c WHERE c.idContribuyente = :idContribuyente"),
    @NamedQuery(name = "Contribuyente.findByNombre", query = "SELECT c FROM Contribuyente c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "Contribuyente.findByApellido1", query = "SELECT c FROM Contribuyente c WHERE c.apellido1 = :apellido1"),
    @NamedQuery(name = "Contribuyente.findByApellido2", query = "SELECT c FROM Contribuyente c WHERE c.apellido2 = :apellido2"),
    @NamedQuery(name = "Contribuyente.findByNifnie", query = "SELECT c FROM Contribuyente c WHERE c.nifnie = :nifnie"),
    @NamedQuery(name = "Contribuyente.findByDireccion", query = "SELECT c FROM Contribuyente c WHERE c.direccion = :direccion"),
    @NamedQuery(name = "Contribuyente.findByNumero", query = "SELECT c FROM Contribuyente c WHERE c.numero = :numero"),
    @NamedQuery(name = "Contribuyente.findByPaisCCC", query = "SELECT c FROM Contribuyente c WHERE c.paisCCC = :paisCCC"),
    @NamedQuery(name = "Contribuyente.findByCcc", query = "SELECT c FROM Contribuyente c WHERE c.ccc = :ccc"),
    @NamedQuery(name = "Contribuyente.findByIban", query = "SELECT c FROM Contribuyente c WHERE c.iban = :iban"),
    @NamedQuery(name = "Contribuyente.findByEEmail", query = "SELECT c FROM Contribuyente c WHERE c.eEmail = :eEmail"),
    @NamedQuery(name = "Contribuyente.findByExencion", query = "SELECT c FROM Contribuyente c WHERE c.exencion = :exencion"),
    @NamedQuery(name = "Contribuyente.findByBonificacion", query = "SELECT c FROM Contribuyente c WHERE c.bonificacion = :bonificacion"),
    @NamedQuery(name = "Contribuyente.findByFechaAlta", query = "SELECT c FROM Contribuyente c WHERE c.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "Contribuyente.findByFechaBaja", query = "SELECT c FROM Contribuyente c WHERE c.fechaBaja = :fechaBaja")})
public class Contribuyente implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idContribuyente")
    private Integer idContribuyente;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellido1")
    private String apellido1;
    @Column(name = "apellido2")
    private String apellido2;
    @Column(name = "NIFNIE")
    private String nifnie;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "numero")
    private String numero;
    @Column(name = "paisCCC")
    private String paisCCC;
    @Column(name = "CCC")
    private String ccc;
    @Column(name = "IBAN")
    private String iban;
    @Column(name = "eEmail")
    private String eEmail;
    @Column(name = "exencion")
    private Character exencion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "bonificacion")
    private Double bonificacion;
    @Column(name = "fechaAlta")
    @Temporal(TemporalType.DATE)
    private Date fechaAlta;
    @Column(name = "fechaBaja")
    @Temporal(TemporalType.DATE)
    private Date fechaBaja;
    @OneToMany(mappedBy = "idContribuyente")
    private Collection<Lecturas> lecturasCollection;
    @OneToMany(mappedBy = "idContribuyente")
    private Collection<Recibos> recibosCollection;
    @OneToMany(mappedBy = "idContribuyente")
    private Collection<RelContribuyenteOrdenanza> relContribuyenteOrdenanzaCollection;
    // Atributos Propios (No persistentes)
    @Transient
    private String emailGenerado;
    
    @Transient
    private boolean nifValido;

    public Contribuyente() {
    }

    public Contribuyente(Integer idContribuyente) {
        this.idContribuyente = idContribuyente;
    }

    public Integer getIdContribuyente() {
        return idContribuyente;
    }

    public void setIdContribuyente(Integer idContribuyente) {
        this.idContribuyente = idContribuyente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getNifnie() {
        return nifnie;
    }

    public void setNifnie(String nifnie) {
        this.nifnie = nifnie;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getPaisCCC() {
        return paisCCC;
    }

    public void setPaisCCC(String paisCCC) {
        this.paisCCC = paisCCC;
    }

    public String getCcc() {
        return ccc;
    }

    public void setCcc(String ccc) {
        this.ccc = ccc;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getEEmail() {
        return eEmail;
    }

    public void setEEmail(String eEmail) {
        this.eEmail = eEmail;
    }

    public Character getExencion() {
        return exencion;
    }

    public void setExencion(Character exencion) {
        this.exencion = exencion;
    }

    public Double getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(Double bonificacion) {
        this.bonificacion = bonificacion;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    @XmlTransient
    public Collection<Lecturas> getLecturasCollection() {
        return lecturasCollection;
    }

    public void setLecturasCollection(Collection<Lecturas> lecturasCollection) {
        this.lecturasCollection = lecturasCollection;
    }

    @XmlTransient
    public Collection<Recibos> getRecibosCollection() {
        return recibosCollection;
    }

    public void setRecibosCollection(Collection<Recibos> recibosCollection) {
        this.recibosCollection = recibosCollection;
    }

    @XmlTransient
    public Collection<RelContribuyenteOrdenanza> getRelContribuyenteOrdenanzaCollection() {
        return relContribuyenteOrdenanzaCollection;
    }

    public void setRelContribuyenteOrdenanzaCollection(Collection<RelContribuyenteOrdenanza> relContribuyenteOrdenanzaCollection) {
        this.relContribuyenteOrdenanzaCollection = relContribuyenteOrdenanzaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContribuyente != null ? idContribuyente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Contribuyente)) {
            return false;
        }
        Contribuyente other = (Contribuyente) object;
        if ((this.idContribuyente == null && other.idContribuyente != null) || (this.idContribuyente != null && !this.idContribuyente.equals(other.idContribuyente))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pojos.Contribuyente[ idContribuyente=" + idContribuyente + " ]";
    }
    
    public String getEmailGenerado() {
        return emailGenerado;
    }

    public void setEmailGenerado(String emailGenerado) {
        this.emailGenerado = emailGenerado;
    }

    public boolean isNifValido() {
        return nifValido;
    }

    public void setNifValido(boolean nifValido) {
        this.nifValido = nifValido;
    }
    
}
