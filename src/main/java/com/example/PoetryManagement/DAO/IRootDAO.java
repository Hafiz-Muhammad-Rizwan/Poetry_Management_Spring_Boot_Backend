package com.example.PoetryManagement.DAO;

import java.util.List;

import com.example.PoetryManagement.DTO.RootContextDTO;
import com.example.PoetryManagement.DTO.RootDTO;

public interface IRootDAO {
    
   
    boolean addRoot(RootDTO root);
    
    
    RootDTO getRootById(int rootId);
    
    
    RootDTO getRootByText(String rootText, Long userId);
    
    
    List<RootContextDTO> getRootsByUserId(Long userId);
}
