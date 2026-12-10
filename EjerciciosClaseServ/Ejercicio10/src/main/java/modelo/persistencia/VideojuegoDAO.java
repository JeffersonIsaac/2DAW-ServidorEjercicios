package modelo.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import modelo.entidad.Videojuego;

import java.util.List;

public class VideojuegoDAO implements AutoCloseable {
    private  final EntityManagerFactory factoria =  Persistence.createEntityManagerFactory("VideojuegosJPA");
    private Videojuego videojuego;

    public List<Videojuego> listarVideojuegos(){
        try(EntityManager em = factoria.createEntityManager()){
            EntityTransaction transa = em.getTransaction();
            try {
                transa.begin();
                List<Videojuego> videojuegos = em.createQuery(
                        "select v from Videojuego v order by v.id ", Videojuego.class).getResultList();
                transa.commit();
                return videojuegos;
            }finally {
                if(transa.isActive()) transa.rollback();
            }
        }
    }
    public Videojuego buscarVideojuego(long id){
        try(EntityManager em = factoria.createEntityManager()){
            EntityTransaction transa = em.getTransaction();
            try {
                transa.begin();
                Videojuego videojuego = em.find(Videojuego.class, id);
                transa.commit();
                return videojuego;
            }finally {
                if(transa.isActive()) transa.rollback();
            }
        }
    }

    public void crearVideojuego(String nombre,int nota, double precio){
        try(EntityManager em = factoria.createEntityManager()){
            EntityTransaction transa = em.getTransaction();
            try {
                transa.begin();
                em.persist(new Videojuego(nombre,nota,precio));
                transa.commit();
            }finally {
                if(transa.isActive()) transa.rollback();
            }
        }
    }
    public boolean actualizarVideojuego(long id, String nombre, int nota, double precio){
        try(EntityManager em = factoria.createEntityManager()){
            EntityTransaction transa = em.getTransaction();
            try {
                transa.begin();
                Videojuego videojuego = em.find(Videojuego.class, id);
                if(videojuego != null){
                    videojuego.setNombre(nombre);
                    videojuego.setNota(nota);
                    videojuego.setPrecio(precio);
                    em.merge(videojuego);
                    transa.commit();
                    return true;
                }else  {
                    transa.rollback();
                    return false;
                }
            }finally {
                if(transa.isActive()) transa.rollback();
            }
        }
    }
    public boolean eliminarVideojuego(long id){
        try(EntityManager em = factoria.createEntityManager()){
            EntityTransaction transa = em.getTransaction();
            try {
                transa.begin();
                Videojuego videojuego = em.find(Videojuego.class, id);
                if(videojuego != null){
                    em.remove(videojuego);
                    transa.commit();
                    return true;
                }else {
                    transa.rollback();
                    return false;
                }
            }finally {
                if(transa.isActive()) transa.rollback();
            }
        }
    }

    @Override
    public void close() {
        factoria.close();
    }
}
