package service;

import model.Vehiculo;
import repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository repo;

    public List<Vehiculo> listarTodos() {
        return repo.findAll();
    }

    public Optional<Vehiculo> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        return repo.save(vehiculo);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}