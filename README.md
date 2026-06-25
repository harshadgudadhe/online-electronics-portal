\# Online Electronics Portal



A full-stack e-commerce web application for browsing and purchasing electronic products, built using core Java web technologies. The platform supports two types of users — customers who can browse products and place orders, and admins who manage the product catalog.



\## Features



\- \*\*Customer Login \& Registration\*\* — secure signup/login for customers

\- \*\*Admin Panel\*\* — admin can add, view, edit, and delete products from inventory

\- \*\*Product Catalog\*\* — customers can browse available electronics with live pricing and stock

\- \*\*Buy Flow\*\* — customers select a product and quantity, with instant order confirmation

\- \*\*Order Summary\*\* — generates a final bill on checkout (payment gateway integration planned for a future version)

\- \*\*Responsive Design\*\* — built with Bootstrap, accessible across desktop and mobile devices



\## Tech Stack



| Layer | Technology |

|---|---|

| Frontend | HTML, CSS, Bootstrap |

| Backend | Java Servlets, JSP |

| Database Connectivity | JDBC |

| Database | Oracle |

| Server | Apache Tomcat |



\## Project Structure



```

online-electronics-portal/

├── src/

│   └── main/

│       └── java/

│           └── com/pack1/        # Servlets, DAO classes

├── WebContent/ (or webapp/)      # JSP pages, CSS, static assets

├── .gitignore

└── README.md

```



\## Getting Started



\### Prerequisites



\- JDK 8 or above

\- Apache Tomcat 9 (or compatible version)

\- Oracle Database (with a configured schema/user)

\- Eclipse IDE (or any Java EE-supporting IDE)

\- Oracle JDBC driver (ojdbc.jar) added to your build path



\### Setup Instructions



1\. \*\*Clone the repository\*\*

&#x20;  ```bash

&#x20;  git clone https://github.com/harshadgudadhe/online-electronics-portal.git

&#x20;  ```



2\. \*\*Import into Eclipse\*\*

&#x20;  - Open Eclipse → `File` → `Import` → `Existing Projects into Workspace`

&#x20;  - Select the cloned folder



3\. \*\*Configure the database\*\*

&#x20;  - Create the required tables in your Oracle database (see `/sql` folder if included, or set up schema manually)

&#x20;  - Update your DB connection details (URL, username, password) in the DAO/connection class



4\. \*\*Add Tomcat Server\*\*

&#x20;  - In Eclipse, go to `Window` → `Preferences` → `Server` → `Runtime Environments` → add Apache Tomcat

&#x20;  - Right-click project → `Run As` → `Run on Server`



5\. \*\*Access the application\*\*

&#x20;  - Once deployed, open your browser at:

&#x20;    ```

&#x20;    http://localhost:8086/ONLINE\_ELECTRONICS\_PORTAL/

&#x20;    ```

&#x20;    (Port may vary based on your Tomcat configuration — check your `server.xml` or Eclipse server settings.)



\## Screenshots



\### Home Page

!\[Home Page](screenshots/home-page.png)



\### Admin Login

!\[Admin Login](screenshots/admin-login.png)



\### Customer Login

!\[Customer Login](screenshots/customer-login.png)



\### Admin Dashboard

!\[Admin Dashboard](screenshots/admin-dashboard.png)



\### Add Product (Admin)

!\[Add Product](screenshots/add-product.png)



\### Product Inventory (Admin View)

!\[Product Inventory - Admin](screenshots/product-inventory-admin.png)



\### Product Catalog (Customer View)

!\[Product Catalog - Customer](screenshots/product-catalog-customer.png)



\### Buy Product

!\[Buy Product](screenshots/buy-product.png)



\### Order Confirmation

!\[Order Confirmed](screenshots/order-confirmed.png)



\### Logout (Admin \& Customer)

!\[Admin Logout](screenshots/admin-logout.png)

!\[Customer Logout](screenshots/customer-logout.png)



\## Future Enhancements



\- Integrate a real payment gateway (Razorpay/Stripe sandbox)

\- Add order history for customers

\- Add search and filter for products



\## Author



\*\*Harshad Gudadhe\*\*

Feel free to connect or reach out with feedback!

