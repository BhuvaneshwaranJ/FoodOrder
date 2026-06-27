import java.util.*;
class Customer {
  private long userId;
  private String name;
  private String password;
  private  String address;
  private String phoneNumber;
  static Scanner scanner = new Scanner(System.in);

  public void addUser(long userId) {
    this.userId = userId;
    System.out.print("Enter Name : ");
    this.name = scanner.nextLine();
    System.out.print("Enter Password : ");
    this.password = scanner.nextLine();
    System.out.print("Enter address : ");
    this.address = scanner.nextLine();
    System.out.print("Enter Phone no : ");
    this.phoneNumber = scanner.nextLine();
  }

  public long getUserId() {
    return userId;
  }

  public String getName() {
    return name;
  }

  public String getPassword() {
    return password;
  }

  public String getAddress() {
    return address;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public static Scanner getScanner() {
    return scanner;
  }
}
 class Delivery {
  private long deliveryId;
  private long orderId;
  private long customerId;
  private String deliveryStatus;

  public Delivery(long deliveryId, long orderId, long customerId) {
    this.deliveryId = deliveryId;
    this.orderId = orderId;
    this.customerId = customerId;
    this.deliveryStatus = "Placed";
  }

  public long getOrderId() {
    return orderId;
  }

  public long getCustomerId() {
    return customerId;
  }

  public String getDeliveryStatus() {
    return deliveryStatus;
  }

  public void updateStatus(String status) {
    this.deliveryStatus = status;
  }
}
class Restaurant {
  private long restId;
  private String restName;
  private String managerId;
  private String password;
  private long foodId = 1;
  private String restRating = "0.0";
  private List<List<String>> foodList = new ArrayList <> (); // id, name, price, category
  private List<List<String>> orderList = new ArrayList <> (); // orderId, foodId, customerId, amount, price, status
  private List<Delivery> deliveryList = new ArrayList<>();
  Scanner scanner = new Scanner(System.in);

  /**
   * Adds a restaurant to the system.
   * @param id
   */
  public void addRestaurant(long id) {
    this.restId = id;
    System.out.println("Enter Restaurant name : ");
    this.restName = scanner.nextLine();
    System.out.println("Enter Manager Id : ");
    this.managerId = scanner.nextLine();
    System.out.println("Enter Password : ");
    this.password = scanner.nextLine();
  }

  // Getters

  public long getRestId() {
    return restId;
  }

  public String getRestName() {
    return restName;
  }

  public String getManagerId() {
    return managerId;
  }

  public String getPassword() {
    return password;
  }

  public long getFoodId() {
    return foodId;
  }

  public String getRestRating() {
    return restRating;
  }

  public List<List<String>> getFoodList() {
    return foodList;
  }

  /**
   * Displays the details of the restaurant.
   */
  public void viewRestaurant() {
    System.out.println("Restaurant ID : " + this.restId);
    System.out.println("Restaurant Name : " + this.restName);
    System.out.println("Manager ID : " + this.managerId);
    System.out.println();
  }

  /**
   * Adds a food item to the restaurant's menu.
   */
  public void addFoodItem() {
    List<String> foodItem = new ArrayList<>();
    foodItem.add(String.valueOf(foodId));
    System.out.println("Enter Food Name : ");
    foodItem.add(scanner.nextLine());
    System.out.println("Enter Food Price : ");
    foodItem.add(scanner.nextLine());
    System.out.println("Enter Food Category (Veg / Non-Veg / Juice / Dessert): ");
    foodItem.add(scanner.nextLine());
    foodList.add(foodItem);
    System.out.println("Food Item Added Successfully with Food ID : " + foodId);
    foodId++;
  }

  /**
   * Displays the food items in the restaurant's menu.
   */
  public void viewFoodItems() {
    if (foodList.isEmpty()) {
      System.out.println("No Food Items Available");
    } else {
      for (List<String> foodItem : foodList) {
        System.out.println("Food ID : " + foodItem.get(0));
        System.out.println("Food Name : " + foodItem.get(1));
        System.out.println("Food Price : " + foodItem.get(2));
        System.out.println("Food Category : " + foodItem.get(3));
        System.out.println();
      }
    }
  }

  /**
   * Removes a food item from the restaurant's menu.
   */
  public void removeFoodItem() {
    System.out.println("Enter Food ID to Remove : ");
    String id = scanner.nextLine();
    boolean found = false;
    for (List<String> foodItem : foodList) {
      if (foodItem.get(0).equals(id)) {
        foodList.remove(foodItem);
        System.out.println("Food Item Removed Successfully");
        found = true;
        break;
      }
    }
    if (!found) {
      System.out.println("Food Item Not Found");
    }
  }

  /**
   * Places an order for a food item by a customer.
   * @param c
   */
  public void placeOrder(Customer c) {
    if (foodList.isEmpty()) {
      System.out.println("No Food Items Available");
    } else {
      System.out.println("Food Items Available : ");
      for (List<String> foodItem : foodList) {
        System.out.println("Food ID : " + foodItem.get(0));
        System.out.println("Food Name : " + foodItem.get(1));
        System.out.println("Food Price : " + foodItem.get(2));
        System.out.println("Food Category : " + foodItem.get(3));
        System.out.println();
      }
      System.out.println("Enter Food ID to Order : ");
      String id = scanner.nextLine();
      boolean found = false;
      for (List<String> foodItem : foodList) {
        if (foodItem.get(0).equals(id)) {
          List<String> order = new ArrayList<>();

          order.add(String.valueOf(orderList.size() + 1)); // orderId
          order.add(foodItem.get(0)); // foodId
          order.add(String.valueOf(c.getUserId())); // customerId
          System.out.println("Enter Amount : ");
          order.add(scanner.nextLine()); // amount
          order.add(foodItem.get(2)); // price
          order.add("Placed"); // status

          orderList.add(order);

          long deliveryId = deliveryList.size() + 1;
          Delivery d = new Delivery(deliveryId, Long.parseLong(order.get(0)), c.getUserId());
          deliveryList.add(d);

          System.out.println("Order Placed Successfully with Order ID : " + order.get(0));
          System.out.println();

          found = true;
          break;
        }
      }
      if (!found) {
        System.out.println("Food Item Not Found");
      }
    }
  }

  /**
   * Displays the order status of a customer.
   * @param c
   */
  public void viewOrderStatus(Customer c) {
    boolean found = false;
    for (List<String> order : orderList) {
      if (order.get(2).equals(String.valueOf(c.getUserId()))) {

        System.out.println("Order ID : " + order.get(0));
        System.out.println("Food ID : " + order.get(1));
        System.out.println("Amount : " + order.get(3));
        System.out.println("Price : " + order.get(4));

        for (Delivery d : deliveryList) {
          if (d.getOrderId() == Long.parseLong(order.get(0))) {
            System.out.println("Status : " + d.getDeliveryStatus());
          }
        }

        System.out.println();
        found = true;
      }
    }
    if (!found) {
      System.out.println("No Orders Found");
    }
  }


  /**
   * Updates the delivery status of an order.
   */
  public void updateDeliveryStatus() {
    System.out.println("Enter Order ID : ");
    String id = scanner.nextLine();

    for (Delivery d : deliveryList) {
      if (d.getOrderId() == Long.parseLong(id)) {
        System.out.println("Enter new status (Preparing / Out / Delivered) : ");
        d.updateStatus(scanner.nextLine());
        System.out.println("Status Updated Successfully");
        return;
      }
    }

    System.out.println("Order not found");
  }
}


public class Foodorder1 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String adminId = "ADMIN";
    String adminPass = "Admin123_";
    long userId = 1;
    long restId = 1;

    List<Restaurant> restList = new ArrayList<>();
    List<Customer> userList = new ArrayList<>();

    // Main Menu
    while (true) {
      System.out.println("\n====MENU====");
      System.out.println("1) Register");
      System.out.println("2) Login");
      System.out.println("3) Exit");
      System.out.print("Enter a choice : ");

      switch (Integer.parseInt(scanner.nextLine())) {

        case 1: {
          Customer user = new Customer();
          user.addUser(userId);
          userList.add(user);

          System.out.println("User Registered Successfully with User ID : " + userId);
          System.out.println();
          userId++;
          break;
        }

        case 2: {
          System.out.println("\n1) Admin Login");
          System.out.println("2) Manager Login");
          System.out.println("3) Customer Login");
          System.out.println("4) Back to Main Menu");
          System.out.print("Enter a choice : ");

          switch (Integer.parseInt(scanner.nextLine())) {

            // Admin Login
            case 1: {
              System.out.print("Enter Admin ID : ");
              String id = scanner.nextLine();

              System.out.print("Enter Admin Password : ");
              String pass = scanner.nextLine();

              if (adminId.equals(id) && adminPass.equals(pass)) {
                System.out.println("Admin Login Successful\n");

                while (true) {
                  System.out.println("\n====Admin Menu====");
                  System.out.println("1) Add Restaurant");
                  System.out.println("2) View Restaurants");
                  System.out.println("3) Logout");
                  System.out.print("Enter a choice : ");

                  String choice = scanner.nextLine();

                  switch (Integer.parseInt(choice)) {

                    case 1: {
                      Restaurant rest = new Restaurant();
                      rest.addRestaurant(restId);
                      restList.add(rest);

                      System.out.println("Restaurant Added Successfully with Restaurant ID : " + restId);
                      System.out.println();
                      restId++;
                      break;
                    }

                    case 2: {
                      if (restList.size() == 0) {
                        System.out.println("No Restaurants Available");
                      } else {
                        for (Restaurant r : restList) {
                          r.viewRestaurant();
                        }
                      }
                      System.out.println();
                      break;
                    }

                    case 3: {
                      System.out.println("Admin Logged Out Successfully\n");
                      break;
                    }

                    default: {
                      System.out.println("Invalid Choice\n");
                    }
                  }

                  if (Integer.parseInt(choice) == 3) {
                    break;
                  }
                }

              } else {
                System.out.println("Invalid Admin Credentials\n");
              }
              break;
            }

            // Manager Login
            case 2 : {
              System.out.println("Enter Manager ID : ");
              String id = scanner.nextLine();
              System.out.println("Enter Manager Password : ");
              String pass = scanner.nextLine();
              boolean found = false;
              for (Restaurant r : restList) {
                if (r.getManagerId().equals(id) && r.getPassword().equals(pass)) {
                  System.out.println("Manager Login Successful\n");
                  found = true;

                  while(true) {
                    System.out.println("\n====Manager Menu====");
                    System.out.println("1) Add Food Item");
                    System.out.println("2) Remove Food Item");
                    System.out.println("3) View Food Items");
                    System.out.println("4) Update Delivery Status");
                    System.out.println("5) Logout");
                    System.out.print("Enter a choice : ");
                    String choice = scanner.nextLine();

                    switch(Integer.parseInt(choice)) {
                      case 1 : {
                        r.addFoodItem();
                        System.out.println();
                        break;
                      }
                      case 2 : {
                        r.removeFoodItem();
                        System.out.println();
                        break;
                      }
                      case 3 : {
                        r.viewFoodItems();
                        break;
                      }
                      case 4 : {
                        r.updateDeliveryStatus();
                        System.out.println();
                        break;
                      }
                      case 5 : {
                        System.out.println("Manager Logged Out Successfully\n");
                        break;
                      }
                    }
                    if(choice.equals("5")) {
                      break;
                    }

                  }
                  break;
                }
              }
              if (!found) {
                System.out.println("Invalid Manager Credentials\n");
              }
              break;
            }

            // Customer Login
            case 3 : {
              System.out.println("Enter User ID : ");
              String id = scanner.nextLine();
              System.out.println("Enter User Password : ");
              String pass = scanner.nextLine();
              boolean found = false;
              for (Customer c : userList) {
                if (c.getUserId() == Long.parseLong(id) && c.getPassword().equals(pass)) {
                  System.out.println("Customer Login Successful\n");
                  found = true;

                  while(true) {
                    System.out.println("\n====Customer Menu====");
                    System.out.println("1) View Restaurants");
                    System.out.println("2) Choose a Restaurant");
                    System.out.println("3) Logout");
                    System.out.print("Enter a choice : ");
                    String choice = scanner.nextLine();

                    switch(Integer.parseInt(choice)) {
                      case 1 : {
                        if (restList.size() == 0) {
                          System.out.println("No Restaurants Available");
                        } else {
                          for (Restaurant r : restList) {
                            r.viewRestaurant();
                          }
                        }
                        break;
                      }
                      case 2 : {
                        System.out.println("Enter Restaurant ID : ");
                        String restaurantId = scanner.nextLine();
                        boolean restFound = false;
                        for (Restaurant r : restList) {
                          if (r.getRestId() == Long.parseLong(restaurantId)) {
                            restFound = true;
                            System.out.println("Restaurant Selected Successfully\n");
                            r.viewFoodItems();

                            while(true) {
                              System.out.println("\n====Order Menu====");
                              System.out.println("1) Place order");
                              System.out.println("2) Delivery Status");
                              System.out.println("3) Back to Customer Menu");
                              System.out.print("Enter a choice : ");
                              String orderChoice = scanner.nextLine();
                              switch(Integer.parseInt(orderChoice)) {
                                case 1 : {
                                  r.placeOrder(c);
                                  break;
                                }

                                case 2 : {
                                  r.viewOrderStatus(c);
                                  break;
                                }

                                case 3 : {
                                  System.out.println("Returning to Customer Menu...\n");
                                  break;
                                }
                              }
                              if(orderChoice.equals("2")) {
                                break;
                              } 
                            }
                            break;
                          }
                        }
                        if (!restFound) {
                          System.out.println("Invalid Restaurant ID\n");
                        }
                        break;
                      }
                      case 3 : {
                        System.out.println("Customer Logged Out Successfully\n");
                        break;
                      }
                    }
                    if(choice.equals("3")) {
                      break;
                    }
                  }
                  break;
                }
              }
              if (!found) {
                System.out.println("Invalid Customer Credentials\n");
              }
              break;
            }

            default: {
              System.out.println("Invalid Choice\n");
            }
          }
          break;
        }

        case 3: {
          System.out.println("Exiting...");
          return;
        }

        default: {
          System.out.println("Invalid Choice\n");
        }
      }
    }
  }
}