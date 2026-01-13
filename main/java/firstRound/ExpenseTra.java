package firstRound;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.time.LocalDate;
	import java.util.ArrayList;
	import java.util.List;

	public class ExpenseTra {

	    //Here we creating for expense 
	    static class Expense {
	        double amount;
	        String category;
	        LocalDate date;
	        String description;

	        Expense(double amount, String category, LocalDate date, String description) {
	            this.amount = amount;
	            this.category = category;
	            this.date = date;
	            this.description = description;
	        }

//	        @Override
	        public String toString() {
	            return date + " | " + category + " | " + amount + " | " + description;
	        }
	    }

	    
	    private static final List<Expense> expenses = new ArrayList<>();
        
	    
	    
	    public static void main(String[] args) {
	        
	        addExpense(120, "Food", LocalDate.of(2025, 1, 10), "Lunch");
	        addExpense(45, "Transport", LocalDate.of(2025, 1, 10), "Uber");
	        addExpense(0, "Entertainment", LocalDate.of(2025, 1, 11), "Snacks");

	        System.out.println();
	        
	        
	        System.out.println("--> View expenses by date 2025-01-10 ");
	        viewExpensesByDate(LocalDate.of(2025, 1, 10));

	        System.out.println("--> Summary by category 2025-01-10 to 2025-01-11 ");
	        viewSummaryByCategory(LocalDate.of(2025, 1, 10), LocalDate.of(2025, 1, 11));

	        System.out.println("--> Delete expense at index 1 and show all ");
	        deleteExpense(1);
	        viewAllExpenses();
	    }

	    
	    // Add the expense
	    static void addExpense(double amount, String category, LocalDate date, String description) {
	        Expense e = new Expense(amount, category, date, description);
	        expenses.add(e);
	        
	    }

	    // View expense by date
	    static void viewExpensesByDate(LocalDate date) {
	        for (int i = 0; i < expenses.size(); i++) {
	            Expense e = expenses.get(i);
	            if (e.date.equals(date)) {
	                System.out.println(i + " -> " + e);
	            }
	        }
	    }

	    
	    // Here we view the summary by category for a date range
	    static void viewSummaryByCategory(LocalDate from, LocalDate to) {
	        // category -> total
	        java.util.Map<String, Double> summary = new java.util.HashMap<>();

	        for (Expense e : expenses) {
	            if ((e.date.isEqual(from) || e.date.isAfter(from)) &&
	                (e.date.isEqual(to)   || e.date.isBefore(to))) {

	                summary.put(e.category,
	                        summary.getOrDefault(e.category, 0.0) + e.amount);
	            }
	        }

	        for (Entry<String, Double> entry : summary.entrySet()) {
	            System.out.println(entry.getKey() + ": " + entry.getValue());
	        }
	    }

	    // Here we delete expense by index
	    static void deleteExpense(int index) {
	        if (index >= 0 && index < expenses.size()) {
	            expenses.remove(index);
	        } else {
	            System.out.println("Invalid index, cannot delete the data");
	        }
	        
	    }

	    // view all expenses 
	    static void viewAllExpenses() {
	        for (int i = 0; i < expenses.size(); i++) {
	            System.out.println(i + " -> " + expenses.get(i));
	        }
	    }
	    
	}


