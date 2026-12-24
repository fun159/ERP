package de.jonashackt.springbootvuejs.service;

import de.jonashackt.springbootvuejs.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FileService {
    @Autowired
    private FileRepository fileRepository;
}
