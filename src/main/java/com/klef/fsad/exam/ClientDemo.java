package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

/**
 * ClientDemo Class
 * Demonstrates Hibernate ORM operations including:
 * 1. Insert records using persistent object
 * 2. Update records using HQL with positional parameters
 */
public class ClientDemo {
    
    private static SessionFactory sessionFactory;
    
    static {
        try {
            // Initialize SessionFactory
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            sessionFactory = configuration.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    /**
     * Insert movie records using persistent object
     */
    public static void insertMovies() {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // Create and insert Movie 1
            Movie movie1 = new Movie("Inception", "2010-07-16", "Released", 
                                     "Science Fiction", "Christopher Nolan", 148, 8.8, "English");
            session.save(movie1);
            System.out.println("Movie 1 inserted: " + movie1.getName());
            
            // Create and insert Movie 2
            Movie movie2 = new Movie("The Dark Knight", "2008-07-18", "Released", 
                                     "Crime", "Christopher Nolan", 152, 9.0, "English");
            session.save(movie2);
            System.out.println("Movie 2 inserted: " + movie2.getName());
            
            // Create and insert Movie 3
            Movie movie3 = new Movie("Interstellar", "2014-11-07", "Released", 
                                     "Science Fiction", "Christopher Nolan", 169, 8.6, "English");
            session.save(movie3);
            System.out.println("Movie 3 inserted: " + movie3.getName());
            
            // Create and insert Movie 4
            Movie movie4 = new Movie("Avatar", "2009-12-18", "Released", 
                                     "Science Fiction", "James Cameron", 162, 7.8, "English");
            session.save(movie4);
            System.out.println("Movie 4 inserted: " + movie4.getName());
            
            // Create and insert Movie 5
            Movie movie5 = new Movie("Titanic", "1997-12-19", "Released", 
                                     "Romance", "James Cameron", 194, 7.8, "English");
            session.save(movie5);
            System.out.println("Movie 5 inserted: " + movie5.getName());
            
            transaction.commit();
            System.out.println("\nAll movies inserted successfully!");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error inserting movies: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Update movie name using HQL with positional parameters
     * @param movieId - the ID of the movie to update
     * @param newName - the new name for the movie
     */
    public static void updateMovieNameById(int movieId, String newName) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // HQL update query with positional parameters
            String hqlQuery = "UPDATE Movie SET name = ?1 WHERE id = ?2";
            Query<?> query = session.createQuery(hqlQuery);
            query.setParameter(1, newName);
            query.setParameter(2, movieId);
            
            int rowsUpdated = query.executeUpdate();
            
            transaction.commit();
            
            if (rowsUpdated > 0) {
                System.out.println("Movie name updated successfully for ID: " + movieId);
                System.out.println("New name: " + newName);
            } else {
                System.out.println("No movie found with ID: " + movieId);
            }
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating movie name: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Update movie status using HQL with positional parameters
     * @param movieId - the ID of the movie to update
     * @param newStatus - the new status for the movie
     */
    public static void updateMovieStatusById(int movieId, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // HQL update query with positional parameters
            String hqlQuery = "UPDATE Movie SET status = ?1 WHERE id = ?2";
            Query<?> query = session.createQuery(hqlQuery);
            query.setParameter(1, newStatus);
            query.setParameter(2, movieId);
            
            int rowsUpdated = query.executeUpdate();
            
            transaction.commit();
            
            if (rowsUpdated > 0) {
                System.out.println("Movie status updated successfully for ID: " + movieId);
                System.out.println("New status: " + newStatus);
            } else {
                System.out.println("No movie found with ID: " + movieId);
            }
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating movie status: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Update both name and status using HQL with positional parameters
     * @param movieId - the ID of the movie to update
     * @param newName - the new name for the movie
     * @param newStatus - the new status for the movie
     */
    public static void updateMovieNameAndStatusById(int movieId, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // HQL update query with positional parameters
            String hqlQuery = "UPDATE Movie SET name = ?1, status = ?2 WHERE id = ?3";
            Query<?> query = session.createQuery(hqlQuery);
            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, movieId);
            
            int rowsUpdated = query.executeUpdate();
            
            transaction.commit();
            
            if (rowsUpdated > 0) {
                System.out.println("Movie updated successfully for ID: " + movieId);
                System.out.println("New name: " + newName);
                System.out.println("New status: " + newStatus);
            } else {
                System.out.println("No movie found with ID: " + movieId);
            }
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating movie: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Retrieve and display all movies
     */
    public static void displayAllMovies() {
        Session session = sessionFactory.openSession();
        
        try {
            String hqlQuery = "FROM Movie";
            Query<Movie> query = session.createQuery(hqlQuery, Movie.class);
            java.util.List<Movie> movies = query.list();
            
            System.out.println("\n========== All Movies ==========");
            if (movies.isEmpty()) {
                System.out.println("No movies found in database.");
            } else {
                for (Movie movie : movies) {
                    System.out.println(movie);
                }
            }
            System.out.println("================================\n");
            
        } catch (Exception e) {
            System.err.println("Error retrieving movies: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Main method to demonstrate Hibernate HQL operations
     */
    public static void main(String[] args) {
        System.out.println("===== Hibernate HQL Demo - Movie Entity =====\n");
        
        try {
            // I. Insert records using persistent object
            System.out.println("Step 1: Inserting Movie Records...");
            insertMovies();
            
            // Display all movies after insertion
            displayAllMovies();
            
            // II. Update operations using HQL with positional parameters
            System.out.println("Step 2: Updating Movie Name using HQL...");
            updateMovieNameById(1, "Inception: Extended Edition");
            displayAllMovies();
            
            System.out.println("Step 3: Updating Movie Status using HQL...");
            updateMovieStatusById(2, "Streaming");
            displayAllMovies();
            
            System.out.println("Step 4: Updating Both Name and Status using HQL...");
            updateMovieNameAndStatusById(3, "Interstellar: Director's Cut", "Coming Soon");
            displayAllMovies();
            
            System.out.println("\n===== Hibernate HQL Demo Completed Successfully! =====");
            
        } catch (Exception e) {
            System.err.println("Fatal error in ClientDemo: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close the SessionFactory
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
}
