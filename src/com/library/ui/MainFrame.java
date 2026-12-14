package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Borrowable;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MainFrame extends JFrame {
    private final Library library = new Library();
    private DefaultTableModel model;
    private JTable table;
    private final JTextField titleF = new JTextField(), authorF = new JTextField(), yearF = new JTextField();
    private final JTextField searchF = new JTextField(12), borrowerF = new JTextField(10);
    private final JComboBox<String> genreBox = new JComboBox<>(new String[]{"Fiction","Non-Fiction","Fantasy","Science Fiction","Mystery","Biography","Other"});
    private final JLabel status = new JLabel(" Ready");
    private Book editing;
    private final Color bg = new Color(30,30,30), panel = new Color(45,45,45), fg = new Color(220,220,220), field = new Color(60,60,60);

    // TODO: clean up colors later, hardcoded is fine for now
    
    public MainFrame() {
        setTitle("Personal Library Manager");
        setSize(750, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bg);
        buildUI();
        refresh(library.getAll());
    }

    private void style(JTextField f) { f.setBackground(field); f.setForeground(fg); f.setCaretColor(fg); f.setBorder(BorderFactory.createLineBorder(new Color(80,80,80))); }
    private void style(JButton b) { b.setBackground(new Color(70,70,70)); b.setForeground(fg); b.setFocusPainted(false); b.setBorder(BorderFactory.createLineBorder(new Color(90,90,90))); }
    private JLabel lbl(String t) { JLabel l = new JLabel(t); l.setForeground(fg); return l; }

    // random helper thrown here cuz why not
    private void tempMsg(String s) {
        status.setText(s);
    }

    private void buildUI() {
        setLayout(new BorderLayout(5,5));

        JPanel form = new JPanel(new GridLayout(2,4,5,5));
        form.setBackground(panel);
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(80,80,80)),"Add / Edit Book",0,0,null,fg));
        form.add(lbl("Title:")); style(titleF); form.add(titleF);
        form.add(lbl("Author:")); style(authorF); form.add(authorF);
        form.add(lbl("Year:")); style(yearF); form.add(yearF);
        form.add(lbl("Genre:")); genreBox.setBackground(field); genreBox.setForeground(fg); form.add(genreBox);
        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Title","Author","Year","Genre","Status"},0){ public boolean isCellEditable(int r,int c){return false;} };
        table = new JTable(model);
        table.setBackground(panel); table.setForeground(fg); table.setGridColor(new Color(70,70,70));
        table.setSelectionBackground(new Color(90,140,200)); table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(50,50,50)); table.getTableHeader().setForeground(fg);
        table.addMouseListener(new MouseAdapter(){ public void mouseClicked(MouseEvent e){ if(e.getClickCount()==2 && table.getSelectedRow()>=0){ LibraryItem i=library.getById((int)model.getValueAt(table.getSelectedRow(),0)); if(i!=null) status.setText(i.getDetails()); }}});
        JScrollPane sp = new JScrollPane(table); sp.getViewport().setBackground(panel); add(sp, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout()); bottom.setBackground(bg);
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT)); top.setBackground(panel);
        top.add(lbl("Search:")); style(searchF); top.add(searchF);
        JButton sBtn = new JButton("Search"); style(sBtn); sBtn.addActionListener(e -> doSearch()); top.add(sBtn);
        JButton cBtn = new JButton("Clear"); style(cBtn); cBtn.addActionListener(e -> {searchF.setText(""); refresh(library.getAll()); status.setText("Showing all books");}); top.add(cBtn);
        top.add(lbl("  Borrower:")); style(borrowerF); top.add(borrowerF);
        bottom.add(top, BorderLayout.NORTH);

        JPanel button = new JPanel(new FlowLayout()); button.setBackground(panel);
        JButton addB=new JButton("Add"); style(addB); addB.addActionListener(e -> doAdd()); button.add(addB);
        JButton editB=new JButton("Edit"); style(editB); editB.addActionListener(e -> doEdit()); button.add(editB);
        JButton delB=new JButton("Delete"); style(delB); delB.addActionListener(e -> doDelete()); button.add(delB);
        JButton borB=new JButton("Borrow"); style(borB); borB.addActionListener(e -> doBorrow()); button.add(borB);
        JButton retB=new JButton("Return"); style(retB); retB.addActionListener(e -> doReturn()); button.add(retB);
        bottom.add(button, BorderLayout.CENTER);

        status.setForeground(fg); status.setBackground(panel); status.setOpaque(true); status.setBorder(BorderFactory.createEmptyBorder(4,8,4,8));
        bottom.add(status, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }

    private void refresh(List<LibraryItem> list) {
        model.setRowCount(0);
        for (LibraryItem i : list) {
            if (i instanceof Book) {
                Book b = (Book) i;
                model.addRow(new Object[]{b.getId(), b.getTitle(), b.getAuthor(), b.getYear(), b.getGenre(), b.Borrowed()?"Borrowed":"Available"});
            }
        }
    }

    private void doAdd() {
        String t=titleF.getText().trim(), a=authorF.getText().trim(), y=yearF.getText().trim(), g=(String)genreBox.getSelectedItem();
        if(t.isEmpty()||a.isEmpty()){ tempMsg("Error: Title and author cannot be empty."); return; }
        int year; 
        try { 
            year = Integer.parseInt(y); 
        } catch(NumberFormatException e){ 
            status.setText("Error: Year must be a whole number."); 
            return; 
        }
        int cur=java.time.Year.now().getValue();
        if(year<1450||year>cur){ status.setText("Error: Year must be between 1450 and "+cur); return; }
        if(editing!=null){ editing.setTitle(t); editing.setAuthor(a); editing.setYear(year); editing.setGenre(g); library.update(); editing=null; status.setText("Book updated."); }
        else{ library.add(new Book(library.getNextId(),t,year,a,g)); status.setText("Book added."); }
        clear(); refresh(library.getAll());
    }

    private void doEdit() {
        int r=table.getSelectedRow(); if(r<0){ status.setText("Please select a book first."); return; }
        LibraryItem i=library.getById((int)model.getValueAt(r,0));
        if(i instanceof Book){ 
            Book b = (Book) i;
            titleF.setText(b.getTitle()); authorF.setText(b.getAuthor()); yearF.setText(""+b.getYear()); genreBox.setSelectedItem(b.getGenre()); editing=b; status.setText("Editing. Change fields then press Add."); 
        }
    }

    private void doDelete() {
        int r=table.getSelectedRow(); if(r<0){ status.setText("Please select a book first."); return; }
        if(JOptionPane.showConfirmDialog(this,"Delete this book?","Confirm",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
        library.remove(library.getById((int)model.getValueAt(r,0)));
        clear(); refresh(library.getAll()); status.setText("Book deleted.");
    }

    private void doSearch() { 
        List<LibraryItem> res = library.search(searchF.getText()); 
        refresh(res); 
        status.setText("Found "+res.size()+" book(s)."); 
    }

    private void doBorrow() {
        int r=table.getSelectedRow(); 
        if(r<0){ 
            status.setText("Please select a book first."); 
            return; 
        }
        LibraryItem itemData = library.getById((int)model.getValueAt(r,0));
        if(itemData instanceof Borrowable){ 
            Borrowable b = (Borrowable) itemData;
            if(b.Borrowed()){ 
                status.setText("Already borrowed."); 
                return; 
            }
            String n=borrowerF.getText().trim(); 
            if(n.isEmpty()){ 
                status.setText("Enter borrower name."); 
                return; 
            }
            b.borrow(n); 
            refresh(library.getAll()); 
            status.setText("Borrowed by "+n); 
            borrowerF.setText(""); 
        }
    }

    private void doReturn() {
        int r=table.getSelectedRow(); if(r<0){ status.setText("Please select a book first."); return; }
        LibraryItem i=library.getById((int)model.getValueAt(r,0));
        if(i instanceof Borrowable){ 
            Borrowable b = (Borrowable) i;
            if(!b.Borrowed()){ status.setText("Not borrowed."); return; } 
            b.returnLibrary(); 
            refresh(library.getAll()); 
            status.setText("Book returned."); 
        }
    }

    private void clear(){ titleF.setText(""); authorF.setText(""); yearF.setText(""); genreBox.setSelectedIndex(0); editing=null; }
}
