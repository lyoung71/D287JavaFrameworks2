# D287 – JAVA FRAMEWORKS

## Part C 
### Prompt: 

Customize the HTML user interface for your customer’s application. 
The user interface should include the shop name, the product names, and the names of the parts.

### File name (Line number) - Change: 

template.mainscreen.html (14, 19) - Changed name of shop to "The Video Game Store." Also changed title tag to make the new store name
appear in the tab.


## Part D
### Prompt: 

Add an “About” page to the application to describe your chosen customer’s company to 
web viewers and include navigation to and from the “About” page and the main screen.

### File name (Line number) - Change:
template.about.html (1-20) - created about.html to render about page.

controllers.AboutPageController.java (1-14) - created controller to handle
mapping to about page.

templates.mainscreen.html (20) - added button to link to about page.


## Part E
### Prompt:  

Add a sample inventory appropriate for your chosen store to the application. You should have 
five parts and five products in your sample inventory and should not overwrite existing data in the 
database.

### File name (Line number) - Change:

com.example.demo.bootstrap.BootStrapData (42-82; 88-102) - Added conditional logic to populate 
productRepository and outsourcedPartRepository with sample inventories if repositories are empty.




## Part F
### Prompt: 

Add a “Buy Now” button to your product list. 
Your “Buy Now” button must meet each of the following parameters:

•  The “Buy Now” button must be next to the buttons that update and delete products.

• The button should decrement the inventory of that product by one. It should not affect 
    the inventory of any of the associated parts.

•  Display a message that indicates the success or failure of a purchase.

### File name (Line number) - Change:

controllers.AddProductController (131-144) - added conditional mapping logic to AddProductController
to redirect to either failurebuyproduct.html or confirmationbuyproduct.html depending on product inventory.

service.ProductService (19) - added decrementInventory function declaration.

service.ProductServiceImpl (70-84) - added decrementInventory function definition.

templates.about.html (4) - removed logic to prevent automatic refreshing to mainscreen.html.

templates.confirmationbuyproduct.html (1-13) - created page to redirect to upon successful
purchase of product.

templates.failurebuyproduct.html (1-13) - created page to redirect to upon failure to buy 
product.

templates.mainscreen.html (86) - created button to enable the purchase of products.

## Part G
### Prompt: 

Modify the parts to track maximum and minimum inventory by doing the following:

•  Add additional fields to the part entity for maximum and minimum inventory.

•  Modify the sample inventory to include the maximum and minimum fields.

•  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs 
    for the inventory so the user can set the maximum and minimum values.

•  Rename the file the persistent storage is saved to.

•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.

### File name (Line number) - Change:
bootstrap.BootStrapData.java (41-51; 60-61; 70-71; 80-81; 90-91; 100-101) - 
Added logic to set the minimum and maximum inventories for parts that were already in the database.
Added minimum and maximum inventories to sample inventory parts.

controllers.AddInhousePartController (42-44) - Added conditional to validate that inventory is within the min and max range.

controllers.AddOutsourcedPartController (43-45) - Added conditional to validate that inventory is within the min and max range.

domain.Part (31-32; 54-62; 95-102) - Added minInv and maxInv fields to Part class with default values.
Created new contstructor for Part that includes minInv and maxInv parameters. 
Added getter and setter functions for both minInv and maxInv.

templates.InhousePartForm.html (25-26) - Added text inputs for minInv and maxInv to form.

templates.OutsourcedPartForm.html (25-26) - Added text inputs for minInv and maxInv to form.

application.properties (6) - changed persistent storage file name.



## Part H
### Prompt: 

Add validation for between or at the maximum and minimum fields. 
    The validation must include the following:

•  Display error messages for low inventory when adding and updating parts if 
    the inventory is less than the minimum number of parts.

•  Display error messages for low inventory when adding and updating products 
    lowers the part inventory below the minimum.

•  Display error messages when adding and updating parts if the inventory is
    greater than the maximum.

### File name (Line number) - Change:

controllers.AddInhousePartController (42-48) - added conditional logic to throw error if
inventory goes above the maximum inventory level or falls below the minimum inventory level.

controllers.AddOutsourcedPartController (42-48) - added conditional logic to throw error if
inventory goes above the maximum inventory level or falls below the minimum inventory level.

validators.EnufPartsValidator (37) - added conditional logic to throw error if adding additional
product would cause part inventory to fall below minimum. 

## Part I
### Prompt: 

Add at least two unit tests for the maximum and minimum fields to the 
    PartTest class in the test package.

### File name (Line number) - Change:
test.java.com.example.demo.domain.PartTest (104-120) - Added getMinInv test and
getMaxInv test.

## Part J
### Prompt: 

Remove the class files for any unused validators in order to clean your code.

### File name (Line number) - Change: 
validators.DeletePartValidator (whole file) - deleted validators.DeletePartValidator class file.
