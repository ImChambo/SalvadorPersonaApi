package Salvador_20230690.Salvador_20230690.Services;

import Salvador_20230690.Salvador_20230690.Entities.EntityPerson;
import Salvador_20230690.Salvador_20230690.DTO.DTOPerson;
import Salvador_20230690.Salvador_20230690.Exceptions.ExceptionPersonNoEncontrado;
import Salvador_20230690.Salvador_20230690.Exceptions.ExceptionPersonNoRegistrado;
import Salvador_20230690.Salvador_20230690.Repositories.RepositoryPerson;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.util.List;
import java.util.stream.Collectors;

@Service @Slf4j
public class ServicePerson {

    @Autowired
    RepositoryPerson repo;

    public List<DTOPerson>ObtenerPersons(){
        List<EntityPerson> person = repo.findAll();
        return person.stream().map(this::ConvertirADTO).collect(Collectors.toList());
    }

    public DTOPerson ConvertirADTO(EntityPerson entityPerson){
        DTOPerson dto = new DTOPerson();

        dto.setPersonId(entityPerson.getPersonId());
        dto.setPersonFirstname(entityPerson.getPersonFirstname());
        dto.setPersonLastname(entityPerson.getPersonLastname());
        dto.setPersonBirth(entityPerson.getPersonBirth());
        dto.setPersonDni(entityPerson.getPersonDni());
        dto.setPersonAddress(entityPerson.getPersonAddress());
        dto.setPersonEmail(entityPerson.getPersonEmail());
        dto.setPersonPhone(entityPerson.getPersonPhone());
        dto.setUsername(entityPerson.getUsername());

        return dto;
    }

    public DTOPerson InsertarPersons(DTOPerson data){
        if (data == null || data.getPersonFirstname().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        try {
            EntityPerson entity = ConvertirAEntity(data);
            EntityPerson personGuardado = repo.save(entity);
            return ConvertirADTO(personGuardado);
        }catch (Exception e){
            throw new ExceptionPersonNoRegistrado("La persona no pudo ser registrada");
        }
    }

    public EntityPerson ConvertirAEntity(DTOPerson data){
        EntityPerson entity = new EntityPerson();

        entity.setPersonFirstname(data.getPersonFirstname());
        entity.setPersonLastname(data.getPersonLastname());
        entity.setPersonBirth(data.getPersonBirth());
        entity.setPersonDni(data.getPersonDni());
        entity.setPersonAddress(data.getPersonAddress());
        entity.setPersonPhone(data.getPersonPhone());
        entity.setPersonEmail(data.getPersonEmail());
        entity.setUsername(data.getUsername());

        return entity;
    }


    public DTOPerson ActualizarPerson(Long id, @Valid DTOPerson json){
        EntityPerson existente = repo.findById(id).orElseThrow(() -> new ExceptionPersonNoEncontrado("La persona no fue encontrada"));

        existente.setPersonFirstname(json.getPersonFirstname());
        existente.setPersonLastname(json.getPersonLastname());
        existente.setPersonBirth(json.getPersonBirth());
        existente.setPersonDni(json.getPersonDni());
        existente.setPersonPhone(json.getPersonPhone());
        existente.setPersonAddress(json.getPersonAddress());
        existente.setPersonEmail(json.getPersonEmail());
        existente.setUsername(json.getUsername());

        EntityPerson personActualizado = repo.save(existente);
        return ConvertirADTO(personActualizado);
    }

    public boolean EliminarPerson(Long id){
       try {
           EntityPerson PersonExistente = repo.findById(id).orElse(null);
           if (PersonExistente != null){
               repo.deleteById(id);
               return true;
           }else{
               return false;
           }
       }catch (EmptyResultDataAccessException e){
           throw new EmptyResultDataAccessException("No se pudo eliminar persona con el id" + id + "Volver a intentar", 1);
       }
    }

    public List<DTOPerson> buscarPersonasPorNombre(String nombre) {
        // Obtiene todas las personas de la base de datos
        List<EntityPerson> todasLasPersonas = repo.findAll();

        // Filtra la lista en memoria por el nombre, ignorando mayúsculas y minúsculas
        List<EntityPerson> personasFiltradas = todasLasPersonas.stream()
                .filter(person -> person.getPersonFirstname().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());

        // Convierte las entidades filtradas a DTOs
        return personasFiltradas.stream()
                .map(this::ConvertirADTO)
                .collect(Collectors.toList());
    }


}
