package com.douaa.accessoires.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.douaa.accessoires.dto.AccessoireDTO;
import com.douaa.accessoires.entities.Accessoire;
import com.douaa.accessoires.entities.Couleur;
import com.douaa.accessoires.repos.AccessoireRepository;
import com.douaa.accessoires.repos.CouleurRepository;

@Service
public class AccessoireServiceImpl implements AccessoireService {

    @Autowired
    private AccessoireRepository accessoireRepository;

    @Autowired
    CouleurRepository couleurRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public Accessoire saveAccessoire(Accessoire a) {
        return accessoireRepository.save(a);
    }

    @Override
    public Accessoire updateAccessoire(Accessoire a) {
        return accessoireRepository.save(a);
    }

    @Override
    public void deleteAccessoire(Accessoire a) {
        accessoireRepository.delete(a);
    }

    @Override
    public void deleteAccessoireById(Long id) {
        accessoireRepository.deleteById(id);
    }

    @Override
    public Accessoire getAccessoire(Long id) {
        return accessoireRepository.findById(id).orElse(null);
    }

    @Override
    public List<Accessoire> getAllAccessoires() {
        return accessoireRepository.findAll();
    }

    @Override
    public List<Accessoire> findByDesignation(String designation) {
        return accessoireRepository.findByDesignation(designation);
    }

    @Override
    public List<Accessoire> findByDesignationContains(String designation) {
        return accessoireRepository.findByDesignationContains(designation);
    }

    @Override
    public List<Accessoire> findByDesignationTarif(String designation, Double tarif) {
        return accessoireRepository.findByDesignationTarif(designation, tarif);
    }

    @Override
    public List<Accessoire> findByCouleur(Couleur couleur) {
        return accessoireRepository.findByCouleur(couleur);
    }

    @Override
    public List<Accessoire> findByCouleurIdCoul(Long id) {
        return accessoireRepository.findByCouleurIdCoul(id);
    }

    @Override
    public List<Accessoire> findByOrderByDesignationAsc() {
        return accessoireRepository.findByOrderByDesignationAsc();
    }

    @Override
    public List<Accessoire> trierAccessoiresDesignationsTarif() {
        return accessoireRepository.trierAccessoiresDesignationsTarif();
    }

    @Override
    public Page<Accessoire> getAllAccessoiresParPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return accessoireRepository.findAll(pageable);
    }

    @Override
    public List<Couleur> getAllCouleurs() {
        return couleurRepository.findAll();
    }

    @Override
    public AccessoireDTO convertEntityToDto(Accessoire accessoire) {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
        AccessoireDTO dto = modelMapper.map(accessoire, AccessoireDTO.class);
        return dto;
    }

    @Override
    public Accessoire convertDtoToEntity(AccessoireDTO dto) {
        Accessoire accessoire = modelMapper.map(dto, Accessoire.class);
        return accessoire;
    }

    @Override
    public AccessoireDTO saveAccessoireDTO(AccessoireDTO dto) {
        return convertEntityToDto(accessoireRepository.save(convertDtoToEntity(dto)));
    }

    @Override
    public AccessoireDTO updateAccessoireDTO(AccessoireDTO dto) {
        return convertEntityToDto(accessoireRepository.save(convertDtoToEntity(dto)));
    }

    @Override
    public List<AccessoireDTO> getAllAccessoiresDTO() {
        return accessoireRepository.findAll().stream()
            .map(this::convertEntityToDto)
            .collect(Collectors.toList());
    }
}