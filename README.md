FARMCONNECT – PROJECT SOLUTION
A Farmer-to-Market Supply Chain | Java Console Application
1. Problem Statement
Farmers may find it difficult to manage product listings, stock, and buyer orders in one simple system. Buyers also need a convenient way to view available products, search for an item, compare prices, and place orders. FarmConnect demonstrates a menu-driven application that organizes these basic activities.
2. Proposed Solution
FarmConnect provides separate Farmer and Buyer menus. Farmers can add, view, update, and delete products, monitor stock, view orders, and update order status. Buyers can view and search products, sort products by price, place orders, and view their own order history. Stock is reduced when a valid order is placed.
3. System Workflow
Start → Select Farmer or Buyer → Perform the selected operation → Validate input and availability → Update product/order data → Display result → Return to menu or Exit.
The application uses in-memory arrays. Data is available while the program is running; this version does not save records to a database or file.
4. Modules
Farmer Module: product creation, listing, editing, deletion, order viewing, and order-status updates. Buyer Module: product listing, name search, price sorting, order placement, and order-history viewing. Product Management: stores products in a Product array and performs linear search and Bubble Sort. Order Management: stores orders in an Order array, checks requested quantity, reduces stock, and tracks order status.
5. Design and Java Concepts
Classes: User, Farmer, Buyer, Product, Order, ProductManager, OrderManager, and FarmConnect. Inheritance: Farmer and Buyer extend User. Polymorphism: each subclass overrides displayDetails(). Encapsulation: Product and Order fields are private and accessed through methods. Interface: FarmConnectOperations defines product-view, search, and sort operations. Arrays: Product[50] and Order[100] store records. Algorithms: linear search and Bubble Sort. Exception handling: custom exceptions report invalid products, invalid orders, and insufficient stock.
6. Algorithms
Linear Search: traverse the product array from index 0 to productCount - 1 and compare the product ID or name. Time complexity: O(n). Bubble Sort: compare adjacent product prices and swap when the left price is greater. Time complexity: O(n²) in the average and worst cases; O(1) auxiliary space. Order Placement: validate quantity and product ID, verify available stock, reduce stock, calculate total price, and create an order.
7. Sample Run (Illustrative)
Sample products: Tomato – ₹30 (40 units), Potato – ₹25 (60 units), Onion – ₹35 (25 units). Buyer selects View Products → product list is displayed. Buyer places an order for 2 units of Tomato → order is created with total ₹60 and Tomato stock becomes 38. If a buyer requests more units than available, the program displays an Out of Stock message.
8. How to Compile and Run
Create a folder named farmconnect and save all 12 Java files below inside it. Open a terminal in the parent folder and run:   javac farmconnect/*.java   java farmconnect.FarmConnect Use Java 8 or later. The program is console-based and uses no external libraries.
9. Limitations and Future Enhancements
Current limitations: data is stored only in memory and sample farmer IDs are predefined. Future improvements may include database connectivity, secure login, persistent order history, payment integration, and a graphical or web interface.
10. Complete Java Source Code
The following source is a self-contained reference implementation based on the documented FarmConnect features and the array-based design (without ArrayList). Save each code section in a separate file using the filename shown.
