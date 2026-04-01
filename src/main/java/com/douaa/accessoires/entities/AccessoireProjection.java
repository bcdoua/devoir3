package com.douaa.accessoires.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "designation", types = { Accessoire.class })
public interface AccessoireProjection {
    public String getDesignation();
}
