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

        if ((outsourcedPartRepository.count() == 0 ) && (partRepository.count() == 0)) {
            OutsourcedPart xboxThumbstick = new OutsourcedPart();
            xboxThumbstick.setCompanyName("Microsoft");
            xboxThumbstick.setName("Xbox Controller Thumbstick");
            xboxThumbstick.setInv(5);
            xboxThumbstick.setPrice(20.0);
            xboxThumbstick.setId(100L);
            outsourcedPartRepository.save(xboxThumbstick);

            OutsourcedPart playstationThumbstick = new OutsourcedPart();
            playstationThumbstick.setCompanyName("Sony");
            playstationThumbstick.setName("Playstation Controller Thumbstick");
            playstationThumbstick.setInv(5);
            playstationThumbstick.setPrice(20.0);
            playstationThumbstick.setId(101L);
            outsourcedPartRepository.save(playstationThumbstick);

            OutsourcedPart switchThumbstick = new OutsourcedPart();
            switchThumbstick.setCompanyName("Nintendo");
            switchThumbstick.setName("Switch Controller Thumbstick");
            switchThumbstick.setInv(5);
            switchThumbstick.setPrice(20.0);
            switchThumbstick.setId(102L);
            outsourcedPartRepository.save(switchThumbstick);

            OutsourcedPart xboxLeftTrigger= new OutsourcedPart();
            xboxLeftTrigger.setCompanyName("Microsoft");
            xboxLeftTrigger.setName("Xbox Controller Left Trigger");
            xboxLeftTrigger.setInv(5);
            xboxLeftTrigger.setPrice(20.0);
            xboxLeftTrigger.setId(103L);
            outsourcedPartRepository.save(xboxLeftTrigger);

            OutsourcedPart xboxRightTrigger= new OutsourcedPart();
            xboxRightTrigger.setCompanyName("Microsoft");
            xboxRightTrigger.setName("Xbox Controller Right Trigger");
            xboxRightTrigger.setInv(5);
            xboxRightTrigger.setPrice(20.0);
            xboxRightTrigger.setId(104L);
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
            Product switch2 = new Product("Nintendo Switch 2", 449.99, 15);
            Product xbox = new Product("Xbox Series X", 599.99, 15);
            Product playstation = new Product("PlayStation 5 Pro", 749.99, 15);
            productRepository.save(xbox);
            productRepository.save(playstation);
            productRepository.save(switch2);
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
