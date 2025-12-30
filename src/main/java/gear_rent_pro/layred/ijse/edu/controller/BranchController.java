package gear_rent_pro.layred.ijse.edu.controller;

import java.util.ArrayList;

import gear_rent_pro.layred.ijse.edu.dto.BranchDto;
import gear_rent_pro.layred.ijse.edu.service.ServiceFactory;
import gear_rent_pro.layred.ijse.edu.service.custom.BranchService;


public class BranchController {
    
    private final BranchService branchService = (BranchService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.BRANCH);
    
    public BranchController() throws Exception {
        
    }
    
    public String saveBranch(BranchDto dto) throws Exception {
        return branchService.saveBranch(dto);
    }
    
    public String updateBranch(BranchDto dto) throws Exception {
        return branchService.updateBranch(dto);
    }
    
    public String deleteBranch(String branchId) throws Exception {
        return branchService.deleteBranch(branchId);
    }
    
    public BranchDto searchBranch(String branchId) throws Exception {
        return branchService.searchBranch(branchId);
    }
    
    public ArrayList<BranchDto> findAllBranches() throws Exception {
        return branchService.getAll();
    }
}


    // @FXML
    // void handleEquipment(ActionEvent event) {
    //     loadView("EquipmentManagementScreen.fxml");
    // }
    // @FXML
    // void handleCustomers(ActionEvent event) {
    //     loadView("CustomerManagementScreen.fxml");
    // }
    // @FXML
    // void handleRentals(ActionEvent event) {
    //     loadView("RentalManagementScreen.fxml");
    // }
    // @FXML
    // void handleReports(ActionEvent event) {
    //     loadView("ReportScreen.fxml");
    // }
    // private void loadView(String fxmlFile) {
    //     try {
    //         URL resource = getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/" + fxmlFile);
    //         Parent view = FXMLLoader.load(resource);
    //         mainBorderPane.setCenter(view);
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }

    // @FXML
    // void handleSignOut(ActionEvent event) {
    //     try {
    //         // Close current window and show Login
    //         Stage stage = (Stage) mainBorderPane.getScene().getWindow();
    //         Parent root = FXMLLoader.load(getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/LoginScreen.fxml"));
    //         stage.setScene(new Scene(root));
    //         stage.show();
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }

    // /**
    //  * Helper method to swap the center of the BorderPane
    //  */
    // private void loadView(String fxmlFileName) {
    //     try {
    //         URL resource = getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/" + fxmlFileName);
    //         if (resource == null) {
    //             System.err.println("Cannot find FXML file: " + fxmlFileName);
    //             return;
    //         }
    //         Parent view = FXMLLoader.load(resource);
    //         mainBorderPane.setCenter(view);
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }

    // }
    // // --- Action Methods for Header Buttons ---
    // @FXML
    // void handleBranches(ActionEvent event) {
    //     loadView("BranchManagementScreen.fxml");
    // }
    // @FXML
    // void handleCategories(ActionEvent event) {
    //     loadView("CategoryManagementScreen.fxml");
    // }
    // @FXML
    // void handleDashBoard(ActionEvent event) {   
    //     loadView("DashBoardScreen.fxml");
    // }
    
    // @FXML
    // void handleRentals(ActionEvent event) {
    //     loadView("RentalManagementScreen.fxml");
    // }

    // @FXML
    // void handleDashBoard(ActionEvent event) {
    //     loadView("DashBoardScreen.fxml");
    // }
    
    // @FXML
    // void handleCategories(ActionEvent event) {
    //     loadView("CategoryManagementScreen.fxml");
    // }

    // @FXML
    // void handleCustomers(ActionEvent event) {
    //     loadView("CustomerManagementScreen.fxml");
    // }

    // @FXML
    // void handleRentals(ActionEvent event) {
    //     loadView("RentalManagementScreen.fxml");
    // }

    // @FXML
    // void handleDashBoard(ActionEvent event) {
    //     loadView("DashBoardScreen.fxml");
    // }

    // @FXML
    // void handleCategories(ActionEvent event) {
    //     loadView("CategoryManagementScreen.fxml");
    // }
    // @FXML
    // void handleBranches(ActionEvent event) {
    //     loadView("BranchManagementScreen.fxml");
    // }
    // @FXML
    // void handleDashBoard(ActionEvent event) {
    //     loadView("DashBoardScreen.fxml");
    // }
    // @FXML
    // void handleReports(ActionEvent event) {
    //     loadView("ReportScreen.fxml");
    // }
    // @FXML
    // void handleSignOut(ActionEvent event) {
    //     try {
    //         // Close current window and show Login
    //         Stage stage = (Stage) mainBorderPane.getScene().getWindow();
    //         Parent root = FXMLLoader.load(getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/LoginScreen.fxml"));
    //         stage.setScene(new Scene(root));
    //         stage.show();
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }

    // /**
    //  * Helper method to swap the center of the BorderPane
    //  */

    // private void loadView(String fxmlFileName) {
    //     try {
    //         URL resource = getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/" + fxmlFileName);
    //         if (resource == null) {
    //             System.err.println("Cannot find FXML file: " + fxmlFileName);
    //             return;
    //         }
    //         Parent view = FXMLLoader.load(resource);
    //         mainBorderPane.setCenter(view);
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }

    // // --- Action Methods for Header Buttons ---
    // @FXML
    // void handleDashBoard(ActionEvent event) {
    //     loadView("DashBoardScreen.fxml");
    // }
    // @FXML
    // void handleCategories(ActionEvent event) {
    //     loadView("CategoryManagementScreen.fxml");
    // }
    // @FXML   
    // void handleBranches(ActionEvent event) {
    //     loadView("BranchManagementScreen.fxml");
    // }
    // @FXML
    // void handleCustomers(ActionEvent event) {
    //     loadView("CustomerManagementScreen.fxml");
    // }
    // @FXML
    // void handleRentals(ActionEvent event) {
    //     loadView("RentalManagementScreen.fxml");
    // }
    // @FXML
    // void handleReports(ActionEvent event) {
    //     loadView("ReportScreen.fxml");
    // }
    // @FXML
    // void handleSignOut(ActionEvent event) {
    //     try {
    //         // Close current window and show Login
    //         Stage stage = (Stage) mainBorderPane.getScene().getWindow();
    //         Parent root = FXMLLoader.load(getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/LoginScreen.fxml"));
    //         stage.setScene(new Scene(root));
    //         stage.show();
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }
    // /**
    //  * Helper method to swap the center of the BorderPane
    //  */
    // private void loadView(String fxmlFileName) {
    //     try {
    //         URL resource = getClass().getResource("/gear_rent_pro/layred/ijse/edu/view/" + fxmlFileName);
    //         if (resource == null) {
    //             System.err.println("Cannot find FXML file: " + fxmlFileName);
    //             return;
    //         }
    //         Parent view = FXMLLoader.load(resource);
    //         mainBorderPane.setCenter(view);
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }


