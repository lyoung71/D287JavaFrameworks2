package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        for (Part p : partRepository.findAll()) {
            boolean changed = false;

            if (p.getMinInv() == null) { p.setMinInv(0); changed = true; }
            if (p.getMaxInv() == null) { p.setMaxInv(20); changed = true; }

            if (p.getInv() < p.getMinInv()) {p.setInv(p.getMinInv()); changed = true;}
            if (p.getInv() > p.getMaxInv()) {p.setInv(p.getMaxInv()); changed = true;}

            if (changed) partRepository.save(p);
        }

        if ((outsourcedPartRepository.count() == 0 ) && (partRepository.count() == 0)) {
            OutsourcedPart xboxThumbstick = new OutsourcedPart();
            xboxThumbstick.setCompanyName("Microsoft");
            xboxThumbstick.setName("Xbox Controller Thumbstick");
            xboxThumbstick.setInv(5);
            xboxThumbstick.setPrice(20.0);
            xboxThumbstick.setId(100L);
            xboxThumbstick.setMinInv(0);
            xboxThumbstick.setMaxInv(20);
            outsourcedPartRepository.save(xboxThumbstick);

            OutsourcedPart playstationThumbstick = new OutsourcedPart();
            playstationThumbstick.setCompanyName("Sony");
            playstationThumbstick.setName("Playstation Controller Thumbstick");
            playstationThumbstick.setInv(5);
            playstationThumbstick.setPrice(20.0);
            playstationThumbstick.setId(101L);
            playstationThumbstick.setMinInv(0);
            playstationThumbstick.setMaxInv(20);
            outsourcedPartRepository.save(playstationThumbstick);

            OutsourcedPart switchThumbstick = new OutsourcedPart();
            switchThumbstick.setCompanyName("Nintendo");
            switchThumbstick.setName("Switch Controller Thumbstick");
            switchThumbstick.setInv(5);
            switchThumbstick.setPrice(20.0);
            switchThumbstick.setId(102L);
            switchThumbstick.setMinInv(0);
            switchThumbstick.setMaxInv(20);
            outsourcedPartRepository.save(switchThumbstick);

            OutsourcedPart xboxLeftTrigger= new OutsourcedPart();
            xboxLeftTrigger.setCompanyName("Microsoft");
            xboxLeftTrigger.setName("Xbox Controller Left Trigger");
            xboxLeftTrigger.setInv(5);
            xboxLeftTrigger.setPrice(20.0);
            xboxLeftTrigger.setId(103L);
            xboxLeftTrigger.setMinInv(0);
            xboxLeftTrigger.setMaxInv(20);
            outsourcedPartRepository.save(xboxLeftTrigger);

            OutsourcedPart xboxRightTrigger= new OutsourcedPart();
            xboxRightTrigger.setCompanyName("Microsoft");
            xboxRightTrigger.setName("Xbox Controller Right Trigger");
            xboxRightTrigger.setInv(5);
            xboxRightTrigger.setPrice(20.0);
            xboxRightTrigger.setId(104L);
            xboxRightTrigger.setMinInv(0);
            xboxRightTrigger.setMaxInv(20);
            outsourcedPartRepository.save(xboxRightTrigger);
    }
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        long productListLength = productRepository.count();

        if (productListLength == 0) {
            Product xboxController = new Product("Xbox Controller", 64.99, 15);
            Product playstationController = new Product("PlayStation 5 Controller", 74.99, 15);
            Product switch2Controller= new Product("Nintendo Switch 2 Controller", 89.99, 15);
            Product xboxEliteController = new Product("Xbox Elite Controller", 199.99, 15);
            Product playstationProController  = new Product("PlayStation 5 Pro Controller", 199.99, 15);
            productRepository.save(xboxEliteController);
            productRepository.save(playstationProController);
            productRepository.save(switch2Controller);
            productRepository.save(xboxController);
            productRepository.save(playstationController);
        }


        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
