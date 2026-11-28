package com.main.m_cogdell_libraryassignment4;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.grid.Grid;

import java.sql.SQLException;


@Route("")
public class MainView extends VerticalLayout {

    public MainView() {
        add(new H1("Library Management System"));

        TextField searchField = new TextField("Book Title");
        add(searchField);

        Button searchButton = new Button("Search Books");
        add(searchButton);

        Grid<Books> bookGrid = new Grid<>(Books.class);
        add(bookGrid);

        searchButton.addClickListener(event -> {
            DataBaseComm db = null;
            try {
                db = new DataBaseComm();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            try {
                db.connect();
                bookGrid.setItems(db.searchByTitle(searchField.getValue()));
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                try {
                    db.closeConnection();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }// end try-catch
            }//end finally

        }); // end addClickListener lambda expression
    } // end MainView Constructor
}// end MainView class
