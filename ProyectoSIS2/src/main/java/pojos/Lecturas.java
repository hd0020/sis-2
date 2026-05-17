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
@Table(name = "lecturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Lecturas.findAll", query = "SELECT l FROM Lecturas l"),
    @NamedQuery(name = "Lecturas.findById", query = "SELECT l FROM Lecturas l WHERE l.id = :id"),
    @NamedQuery(name = "Lecturas.findByEjercicio", query = "SELECT l FROM Lecturas l WHERE l.ejercicio = :ejercicio"),
    @NamedQuery(name = "Lecturas.findByPeriodo", query = "SELECT l FROM Lecturas l WHERE l.periodo = :periodo"),
    @NamedQuery(name = "Lecturas.findByKgGenerados", query = "SELECT l FROM Lecturas l WHERE l.kgGenerados = :kgGenerados")})
public class Lecturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "ejercicio")
    private String ejercicio;
    @Column(name = "periodo")
    private String periodo;
    @Column(name = "kgGenerados")
    private Integer kgGenerados;
    @JoinColumn(name = "idContribuyente", referencedColumnName = "idContribuyente")
    @ManyToOne
    private Contribuyente idContribuyente;

    public Lecturas() {
    }

    public Lecturas(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEjercicio() {
        return ejercicio;
    }

    public void setEjercicio(String ejercicio) {
        this.ejercicio = ejercicio;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Integer getKgGenerados() {
        return kgGenerados;
    }

    public void setKgGenerados(Integer kgGenerados) {
        this.kgGenerados = kgGenerados;
    }

    public Contribuyente getIdContribuyente() {
        return idContribuyente;
    }

    public void setIdContribuyente(Contribuyente idContribuyente) {
        this.idContribuyente = idContribuyente;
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
        if (!(object instanceof Lecturas)) {
            return false;
        }
        Lecturas other = (Lecturas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pojos.Lecturas[ id=" + id + " ]";
    }
    
}
