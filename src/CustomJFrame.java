import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class CustomJFrame extends JFrame {
	
	//Initialize variables.
	JLabel headingLabel = new JLabel("Personal Information");
	JLabel firstNameLabel = new JLabel("First Name:");
	JLabel lastNameLabel = new JLabel("Last Name:");
	JLabel phoneNumberLabel = new JLabel("Phone Number:");
	JLabel emailLabel = new JLabel("Email:");
	JLabel dietaryLabel = new JLabel("Dietary Questions");
	JLabel genderLabel = new JLabel("Sex:");
	JLabel waterLabel = new JLabel("How many cups of water on average do you drink a day?");
	JLabel mealsLabel = new JLabel("How many meals on average do you eat a day?");
	JLabel checkBoxLabel = new JLabel("Do any of these meals regularly contain:");
	JLabel walkLabel = new JLabel("On average how many miles do you walk in a day?");
	JLabel weightLabel = new JLabel("How much do you weigh?");
	JTextField firstNameTextField = new JTextField(20);
	JTextField lastNameTextField = new JTextField(20);
	JTextField phoneNumberTextField = new JTextField(20);
	JTextField emailTextField = new JTextField(20);
	JRadioButton maleRadioButton = new JRadioButton("Male");
	JRadioButton femaleRadioButton = new JRadioButton("Female");
	JRadioButton preferRadioButton = new JRadioButton("Prefer not to say");
	ButtonGroup radioButtonGroup = new ButtonGroup();
	JSpinner waterIntakeSpinner = new JSpinner(new SpinnerNumberModel(15, 0, 50, 1));
	JSlider mealSlider = new JSlider(0, 10, 3);
	JCheckBox wheatCheckBox = new JCheckBox("Wheat");
	JCheckBox sugarCheckBox = new JCheckBox("Sugar");
	JCheckBox dairyCheckBox = new JCheckBox("Dairy"); 
	JComboBox<String> walkComboBox;
	String[] walkOptions = {" Less than 1 Mile", "More than 1 mile but less than 2 miles", "More than 2 miles but less than 3 miles", "More than 3 miles"};
	JFormattedTextField weightFormattedTextField;
	JButton clearButton = new JButton("Clear");
	JButton submitButton = new JButton("Submit");
	FileHandler fileHandler;
	
	public CustomJFrame(){

		//JFrame surveyFrame = new JFrame();
		GridBagLayout surveyLayout = new GridBagLayout();
		GridBagConstraints surveyConstr = new GridBagConstraints();
		this.setLayout(surveyLayout);
		this.setTitle("Dietary Survey");
		int xCoord = 0;
		int yCoord = 0;		
		this.setSize(500, 700);
		
		//Create format restrictions for weight text box.
		NumberFormat onlyInt = NumberFormat.getIntegerInstance();
		onlyInt.setGroupingUsed(false);
		weightFormattedTextField = new JFormattedTextField(onlyInt);
		//Create walk dropdown menu.
		walkComboBox = new JComboBox<>(walkOptions);
		
		//Create space between components.
		surveyConstr.insets.bottom = 10;
		
		//Establish heading label at top left of frame.
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(headingLabel, surveyConstr);
		
		//Establish first name label directly underneath heading label.
		yCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(firstNameLabel, surveyConstr);
		
		//Establish first name text field to right of first name label.
		xCoord++;
		//xCoord += .5;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(firstNameTextField, surveyConstr);
		
		//Establish last name label directly underneath first name label.
		xCoord--;
		yCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(lastNameLabel, surveyConstr);
		
		//Establish last name text field to right of last name label.
		xCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(lastNameTextField, surveyConstr);
		
		//Establish phone number label directly under last name label.
		xCoord--;
		yCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(phoneNumberLabel, surveyConstr);
		
		//Establish phone number text field to right of phone number label.
		xCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(phoneNumberTextField, surveyConstr);
	
		//Establish email label directly under phone number label.
		xCoord--;
		yCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(emailLabel, surveyConstr);
		
		//Establish email text field to right of email label.
		xCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(emailTextField, surveyConstr);
		
		//Establish sex label directly under email label.
		xCoord--;
		yCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(genderLabel, surveyConstr);
		
		//Create new constraints for radio buttons
		GridBagConstraints sexConstr = new GridBagConstraints();
		sexConstr.anchor = GridBagConstraints.WEST;
		
		//Add radio buttons to radio button group so they can only be selected individually
		radioButtonGroup.add(maleRadioButton);
		radioButtonGroup.add(femaleRadioButton);
		radioButtonGroup.add(preferRadioButton);
		
		//Establish radio buttons directly to the right of sex label, underneath one another
		xCoord++;
		sexConstr.gridx = xCoord;
		sexConstr.gridy = yCoord;
		this.add(maleRadioButton, sexConstr);
		yCoord++;
		sexConstr.gridx = xCoord;
		sexConstr.gridy = yCoord;
		this.add(femaleRadioButton, sexConstr);
		yCoord++;
		sexConstr.gridx = xCoord;
		sexConstr.gridy = yCoord;
		this.add(preferRadioButton, sexConstr);
		
		//Establish dietary questions label under sex label
		surveyConstr.anchor = GridBagConstraints.WEST;
		xCoord--;
		yCoord++;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		this.add(dietaryLabel, surveyConstr);
		
		//Create new constraints for text spanning multiple columns.
		GridBagConstraints longTextConstr = new GridBagConstraints();
		longTextConstr.gridwidth = 3;
		
		//Establish water label under dietary questions label, near center.
		longTextConstr.anchor = GridBagConstraints.CENTER;
		longTextConstr.insets.bottom = 10;
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		this.add(waterLabel, longTextConstr);
		
		//Establish spinner underneath water label
		//xCoord++;
		yCoord++;
		longTextConstr.anchor = GridBagConstraints.CENTER;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		waterIntakeSpinner.setSize(10, 10);
		this.add(waterIntakeSpinner, longTextConstr);
		
		//Establish meals label underneath spinner, to the left
		//xCoord--;
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		this.add(mealsLabel, longTextConstr);
		
		//Establish meal slider underneath meals label, centered
		
		//surveyConstr.weightx = 1;

		xCoord--;
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		mealSlider.setPaintTrack(true);
		mealSlider.setPaintTicks(true);
		mealSlider.setPaintLabels(true);
		mealSlider.setMajorTickSpacing(1);
		mealSlider.setMinorTickSpacing(1);
		this.add(mealSlider, longTextConstr);
		
		//Establish check box label underneath slider, centered
		xCoord++;
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		this.add(checkBoxLabel, longTextConstr);		
		
		//Establish text boxes underneath check box label, side by side
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		longTextConstr.anchor = GridBagConstraints.WEST;
		this.add(dairyCheckBox, longTextConstr);
		longTextConstr.anchor = GridBagConstraints.CENTER;
		this.add(wheatCheckBox, longTextConstr);
		longTextConstr.anchor = GridBagConstraints.EAST;
		this.add(sugarCheckBox, longTextConstr);
		
		//Establish walk label underneath check boxes, centered
		yCoord++;
		longTextConstr.anchor = GridBagConstraints.CENTER;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		this.add(walkLabel, longTextConstr);
		
		//Establish walk drop down box, centered
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		this.add(walkComboBox, longTextConstr);
		
		//Establish weight label
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		this.add(weightLabel, longTextConstr);
		
		//Establish weight text field
		yCoord++;
		longTextConstr.gridx = xCoord;
		longTextConstr.gridy = yCoord;
		weightFormattedTextField.setColumns(18);
		this.add(weightFormattedTextField, longTextConstr);
		
		//Set colors for clear and submit buttons
		clearButton.setBackground(Color.YELLOW);
		submitButton.setBackground(Color.GREEN);
		
		//Create InnerActionListener object.
	    InnerActionListener listener = new InnerActionListener();
		
		//Establish clear and submit buttons on the left and right side, respectively
		yCoord++;
		xCoord--;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		clearButton.addActionListener(e -> listener.clearForm());
		this.add(clearButton, surveyConstr);
		xCoord += 3;
		surveyConstr.gridx = xCoord;
		surveyConstr.gridy = yCoord;
		submitButton.addActionListener(listener);
		this.add(submitButton, surveyConstr);
		
		
		
		
		this.setVisible(true);
		
		//this.pack();
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		/*
		surveyFrame.add(headingLabel);
		surveyFrame.setSize(400, 300);
		format.gridx = 2;
		format.gridy = 0;
		surveyFrame.add(walkComboBox);
		
		surveyFrame.setVisible(true);
		*/
	}
	private class InnerActionListener implements ActionListener {
		
		public void clearForm() {
			firstNameTextField.setText("");
			lastNameTextField.setText("");
			phoneNumberTextField.setText("");
			emailTextField.setText("");
			radioButtonGroup.clearSelection();
			waterIntakeSpinner.setValue(15);
			wheatCheckBox.setSelected(false);
			sugarCheckBox.setSelected(false);
			dairyCheckBox.setSelected(false);
			walkComboBox.setSelectedIndex(0);
			weightFormattedTextField.setText("");
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			String printString = "";

			printString += firstNameTextField.getText() + ",";
			printString += lastNameTextField.getText() + ",";
			printString += phoneNumberTextField.getText() + ",";
			printString += emailTextField.getText() + ",";
			if(radioButtonGroup.getSelection() != null) {
				printString += radioButtonGroup.getSelection().getActionCommand() + ",";
			}
			else {
				printString += "null,";
			}
			
			printString += waterIntakeSpinner.getValue() + ",";
			printString += wheatCheckBox.isSelected() + ",";
			printString += sugarCheckBox.isSelected() + ",";
			printString += dairyCheckBox.isSelected() + ",";
			printString += walkComboBox.getSelectedItem() + ",";
			printString += weightFormattedTextField.getText();
			fileHandler.writeResults(printString);
			clearForm();
			
		}
	}
}
