package cp213;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.print.PrinterJob;
import java.text.DecimalFormat;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * The GUI for the Order class.
 *
 * @author Mwilu Siakachoma
 * @author Abdul-Rahman Mawlood-Yunis
 * @author David Brown
 * @version 2025-09-07
 */
@SuppressWarnings("serial")
public class OrderPanel extends JPanel {

    /**
     * Implements an ActionListener for the 'Print' button. Prints the current
     * contents of the Order to a system printer or PDF.
     */
    private class PrintListener implements ActionListener {

	@Override
	public void actionPerformed(final ActionEvent e) {

	    // your code here

	    final PrinterJob printJob = PrinterJob.getPrinterJob();
	    printJob.setPrintable(order);

	    if (printJob.printDialog()) {

		try {
		    printJob.print();
		} catch (final Exception pe) {
		    System.err.println(pe);
		}
	    }

	}
    }

    /**
     * Implements a FocusListener on a JTextField. Accepts only positive integers,
     * all other values are reset to 0. Adds a new MenuItem to the Order with the
     * new quantity, updates an existing MenuItem in the Order with the new
     * quantity, or removes the MenuItem from the Order if the resulting quantity is
     * 0.
     */
    private class QuantityListener implements FocusListener {
	private MenuItem item = null;

	QuantityListener(final MenuItem item) {
	    this.item = item;
	}

	// your code here

	@Override
	public void focusGained(FocusEvent e) {

	}

	@Override
	public void focusLost(FocusEvent e) {

	    JTextField jtField = (JTextField) e.getSource();

	    String userInput = jtField.getText();
	    int quantity = 0;

	    try {
		quantity = Integer.parseInt(userInput);

		if (quantity < 0) {
		    quantity = 0;
		}
	    } catch (NumberFormatException nfe) {
		quantity = 0;
	    }

	    order.update(item, quantity);
	    jtField.setText(String.valueOf(quantity));

	    subtotalLabel.setText(priceFormat.format(order.getSubTotal()));
	    totalLabel.setText(priceFormat.format(order.getTotal()));
	    taxLabel.setText(priceFormat.format(order.getTaxes()));
	}

    }

    // Attributes
    private Menu menu = null;
    private final Order order = new Order();
    private final DecimalFormat priceFormat = new DecimalFormat("$##0.00");
    private final JButton printButton = new JButton("Print");
    private final JLabel subtotalLabel = new JLabel("0");
    private final JLabel taxLabel = new JLabel("0");
    private final JLabel totalLabel = new JLabel("0");

    private JLabel nameLabels[] = null;
    private JLabel priceLabels[] = null;
    // TextFields for menu item quantities.
    private JTextField quantityFields[] = null;

    /**
     * Displays the menu in a GUI.
     *
     * @param menu The menu to display.
     */
    public OrderPanel(final Menu menu) {
	this.menu = menu;
	this.nameLabels = new JLabel[this.menu.size()];
	this.priceLabels = new JLabel[this.menu.size()];
	this.quantityFields = new JTextField[this.menu.size()];
	this.layoutView();
	this.registerListeners();
    }

    /**
     * Uses the GridLayout to place the labels and buttons.
     */
    private void layoutView() {

	// your code here

	GridLayout gridLayout = new GridLayout(menu.size() + 5, 3);
	this.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
	setLayout(gridLayout);

	JLabel items = new JLabel("Item");
	this.add(items);

	JLabel prices = new JLabel("Price");
	this.add(prices);

	JLabel quantities = new JLabel("Quantity");
	this.add(quantities);

	for (int loop = 0; loop < menu.size(); loop++) {

	    MenuItem item = menu.getItem(loop);
	    nameLabels[loop] = new JLabel(item.getName());
	    this.add(nameLabels[loop]);

	    priceLabels[loop] = new JLabel(item.getTariff().toString());
	    this.add(priceLabels[loop]);

	    quantityFields[loop] = new JTextField("0", 5);
	    this.add(quantityFields[loop]);

	}

	JLabel subtotal = new JLabel("Subtotal:");
	this.add(subtotal);
	this.add(new JLabel(""));
	this.add(subtotalLabel);

	JLabel tax = new JLabel("Tax:");
	this.add(tax);
	this.add(new JLabel(""));
	this.add(taxLabel);

	JLabel total = new JLabel("Total:");
	this.add(total);
	this.add(new JLabel(""));
	this.add(totalLabel);

	this.add(new JLabel(""));
	this.add(printButton);
	this.add(new JLabel(""));

	this.setVisible(true);

    }

    /**
     * Register the widget listeners with the widgets.
     */
    private void registerListeners() {
	// Register the PrinterListener with the print button.
	this.printButton.addActionListener(new PrintListener());

	// your code here

	for (int loop = 0; loop < menu.size(); loop++) {
	    MenuItem food = menu.getItem(loop);
	    quantityFields[loop].addFocusListener(new QuantityListener(food));
	}

    }
}