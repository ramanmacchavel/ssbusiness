package com.ssbusiness.setup.repo;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.Vehicle;

public interface VehicleRepo extends CrudRepository<Vehicle, Integer> {

}
