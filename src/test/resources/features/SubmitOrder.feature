Feature: Purchase the order from ecommerce playform

Background: 
Given i landed on ecommerce page

@Regression
Scenario Outline: positive test data
Given logged in with <email> and <password>
When i adde the product <product> to cart
And checkout <product> and submit the order
Then "THANK YOU FOR ORDER" message is displayed

 Examples:
        | email                   | password     |  product    |
        | medigadda@gmail.com     | Medigadda12  | ZARA COAT 3 |   
        | medchar@gmail.com       | Medigudda12  | ADIDAS      |