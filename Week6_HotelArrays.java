/**
 * Week6_HotelArrays.java
 * 
 * This program demonstrates 1D, 2D, and 3D arrays for hotel management:
 * 1. 1D Array: Weekly revenue tracker (size 7) - calculate total and average
 * 2. 2D Array: Room occupancy (5 floors x 10 rooms) - 1 for occupied, 0 for vacant
 * 3. 3D Array: 3 branches, 5 floors, 10 rooms - Display total occupied
 * 

 */
public class Week6_HotelArrays {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // ========================================
        // PART 1: 1D ARRAY - Weekly Revenue Tracker
        // ========================================
        System.out.println("===================================");
        System.out.println("  PART 1: WEEKLY REVENUE TRACKER");
        System.out.println("===================================");
        
        // Declare and initialize 1D array for 7 days
        double[] weeklyRevenue = new double[7];
        
        // Sample revenue data for 7 days (in KES)
        weeklyRevenue[0] = 25000.0;  // Monday
        weeklyRevenue[1] = 32000.0;  // Tuesday
        weeklyRevenue[2] = 28000.0;  // Wednesday
        weeklyRevenue[3] = 45000.0;  // Thursday
        weeklyRevenue[4] = 50000.0;  // Friday
        weeklyRevenue[5] = 55000.0;  // Saturday
        weeklyRevenue[6] = 38000.0;  // Sunday
        
        // Display daily revenue
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        System.out.println("Daily Revenue:");
        for (int i = 0; i < 7; i++) {
            System.out.println("  " + days[i] + ": KES " + weeklyRevenue[i]);
        }
        
        // Calculate total revenue
        double totalRevenue = 0;
        for (int i = 0; i < 7; i++) {
            totalRevenue += weeklyRevenue[i];
        }
        
        // Calculate average revenue
        double averageRevenue = totalRevenue / 7;
        
        System.out.println();
        System.out.println("Total Revenue: KES " + totalRevenue);
        System.out.println("Average Daily Revenue: KES " + averageRevenue);
        
        // ========================================
        // PART 2: 2D ARRAY - Room Occupancy (5 floors x 10 rooms)
        // ========================================
        System.out.println();
        System.out.println("===================================");
        System.out.println("  PART 2: ROOM OCCUPANCY (One Branch)");
        System.out.println("===================================");
        
        // Declare and initialize 2D array: 5 floors x 10 rooms
        // 1 = occupied, 0 = vacant
        int[][] roomOccupancy = {
            {1, 0, 1, 1, 0, 1, 0, 1, 1, 0},  // Floor 1
            {0, 1, 1, 0, 0, 0, 1, 1, 0, 1},  // Floor 2
            {1, 1, 0, 0, 1, 1, 1, 0, 0, 1},  // Floor 3
            {0, 0, 1, 1, 1, 0, 0, 1, 1, 0},  // Floor 4
            {1, 1, 1, 0, 0, 1, 1, 0, 1, 1}   // Floor 5
        };
        
        int floors = 5;
        int roomsPerFloor = 10;
        
        // Display room occupancy for each floor
        System.out.println("Room Status by Floor (1 = Occupied, 0 = Vacant):");
        for (int floor = 0; floor < floors; floor++) {
            int occupied = 0;
            int vacant = 0;
            
            System.out.print("Floor " + (floor + 1) + ": ");
            for (int room = 0; room < roomsPerFloor; room++) {
                System.out.print(roomOccupancy[floor][room] + " ");
                if (roomOccupancy[floor][room] == 1) {
                    occupied++;
                } else {
                    vacant++;
                }
            }
            System.out.println("| Occupied: " + occupied + ", Vacant: " + vacant);
        }
        
        // Calculate total occupied and vacant rooms
        int totalOccupied = 0;
        int totalVacant = 0;
        
        for (int floor = 0; floor < floors; floor++) {
            for (int room = 0; room < roomsPerFloor; room++) {
                if (roomOccupancy[floor][room] == 1) {
                    totalOccupied++;
                } else {
                    totalVacant++;
                }
            }
        }
        
        System.out.println();
        System.out.println("Summary:");
        System.out.println("  Total Rooms: " + (floors * roomsPerFloor));
        System.out.println("  Total Occupied: " + totalOccupied);
        System.out.println("  Total Vacant: " + totalVacant);
        
        // ========================================
        // PART 3: 3D ARRAY - Multiple Branches
        // ========================================
        System.out.println();
        System.out.println("===================================");
        System.out.println("  PART 3: MULTI-BRANCH OCCUPANCY");
        System.out.println("===================================");
        
        // Declare and initialize 3D array: 3 branches x 5 floors x 10 rooms
        // Branch 1 (same as above)
        int[][][] hotelBranches = new int[3][5][10];
        
        // Sample data for Branch 1
        hotelBranches[0] = roomOccupancy;
        
        // Sample data for Branch 2
        hotelBranches[1] = new int[][] {
            {1, 1, 0, 0, 1, 1, 0, 0, 1, 1},
            {0, 0, 1, 1, 0, 0, 1, 1, 0, 0},
            {1, 0, 0, 1, 1, 0, 0, 1, 1, 0},
            {0, 1, 1, 0, 0, 1, 1, 0, 0, 1},
            {1, 1, 1, 1, 0, 0, 0, 0, 1, 1}
        };
        
        // Sample data for Branch 3
        hotelBranches[2] = new int[][] {
            {0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
            {1, 0, 1, 0, 1, 0, 1, 0, 1, 0},
            {0, 0, 1, 1, 0, 0, 1, 1, 0, 0},
            {1, 1, 0, 0, 1, 1, 0, 0, 1, 1},
            {0, 1, 1, 1, 0, 1, 1, 1, 0, 1}
        };
        
        int branches = 3;
        int totalOccupiedAllBranches = 0;
        
        // Calculate and display occupancy for each branch
        System.out.println("Occupancy by Branch:");
        for (int branch = 0; branch < branches; branch++) {
            int branchOccupied = 0;
            
            for (int floor = 0; floor < 5; floor++) {
                for (int room = 0; room < 10; room++) {
                    branchOccupied += hotelBranches[branch][floor][room];
                }
            }
            
            totalOccupiedAllBranches += branchOccupied;
            System.out.println("  Branch " + (branch + 1) + ": " + branchOccupied + " rooms occupied");
        }
        
        System.out.println();
        System.out.println("===================================");
        System.out.println("  TOTAL OCCUPIED (ALL BRANCHES): " + totalOccupiedAllBranches);
        System.out.println("===================================");
    }
}
