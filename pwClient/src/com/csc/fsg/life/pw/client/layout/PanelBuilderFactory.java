// Copyright 2004 Harish Krishnaswamy
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.csc.fsg.life.pw.client.layout;

import java.awt.Component;
import java.net.URL;
import java.util.List;
import java.util.Map;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import com.csc.fsg.life.pw.client.layout.gen.PlsParser;
import com.csc.fsg.life.pw.client.util.WizardCustomDocument;
import com.jgoodies.forms.builder.PanelBuilder;
import com.jgoodies.forms.factories.Borders;
import com.jgoodies.forms.layout.CellConstraints;
import com.jgoodies.forms.layout.FormLayout;

/* Modifications: T0111 */

/**
 * This factory creates and returns the
 * <code>com.jgoodies.forms.builder.PanelBuilder</code> from a layout
 * specification. The layout is sketched in a text file, in a grid format using
 * simple rules and the rest is taken care of by this factory. The rules of the
 * specification are as follows:
 * <ol>
 * <li>Rows of the grid are terminated by new line characters (a
 * platform-dependent new-line identifier - '\n' in nix systems and '\r\n' in
 * windows systems).</li>
 * <li>Cells of the grid are separated by a '|' (pipe) character.</li>
 * <li>Cell attributes are separated by one or more whitespace (' ')
 * characters. Attribute values that need a whitespace must be enclosed within
 * '"' (double quote) characters.</li>
 * <li>Text following the character '#' up until the end of the cell are
 * considered comments for the cell and will not be parsed.</li>
 * <li>Layout specifications for entire rows and columns are specified as the
 * headings for the rows and columns of the grid as per the requirements of
 * <code>com.jgoodies.forms.layout.FormLayout</code>.</li>
 * <li>Cell contents can be of three types: Separators, Labels and Components.</li>
 * <li>Separators are specified as literal text with a leading '-' character.
 * When the text contains whitespace, it must be enclosed within '"' (double
 * quote) characters.</li>
 * <li>Labels are specified as literal text enclosed within '"' (double quote)
 * characters.
 * <li>Components are specified as text with a leading '@' character. When the
 * text contains whitespace, it must be enclosed within '"' (double quote)
 * characters. The text is the key to the component in the component map
 * provided to the {@link #create(URL, Map)} method.</li>
 * <li>Cells can specify certain optional visual attributes viz. row span
 * (prefixed by 'r='), column span (prefixed by 'c='), horizontal alignment
 * (prefixed by 'h=') and vertical alignment (prefixed by 'v=') in that order
 * followed by certain optional data attributes viz. data type (prefixed by
 * "dt="), data size (prefixed by "ds=") and data case (prefixed by "dc=") in
 * that order. The data size attribute must be specified if data type is
 * specified and the attribute data case can only be specified if data type is
 * specified. Any natural number is a valid attribute value for row span and
 * column span and the default value is 1. The valid values for horizontal
 * alignment are 'L', 'Left', 'C', 'Center', 'R', 'Right', 'D', 'Default', 'F',
 * 'Fill', and that for vertical alignment are 'T', 'Top', 'C', 'Center', 'B',
 * 'Bottom', 'D', 'Default', 'F', 'Fill'. The valid attribute values for data
 * type are "Dec", "Decimal", "Num", "Numeric", "Alp", "Alpha", "Ans",
 * "AlphaNS", "Uid", "UserId", "Cid", "ColId". Any natural number is a valid
 * value for the data size attribute. The valid attribute values for data case
 * are "Uc", "Upper", "Lc", "Lower".</li>
 * <li>All insignificant rows and leading insignificant columns are ignored
 * from the specification. Insignificant rows/columns include rows/columns that
 * are entirely blank or that are entirely commented.</li>
 * <li>The grid layout specification is case-insensitive.
 * </ol>
 * <p>
 * <b>Example: </b> <br>
 * Panel Layout Specification (testForm.pls.txt): <code><pre>
 *   
 *    
 *     #   \  col | #1                    | #2 | #3           | #4 | #5           | #6 | #7
 *     #row \     | right:pref   #comment |3dlu| pref:grow    |7dlu| right:pref   |3dlu| pref:grow  
 *     #-----\-------------------------------------------------------------------------------------
 *     #1  | p    | -General c=7 #---------------
 *     #2  | 3dlu  
 *     #3  | p    | &quot;Company&quot;         v=T |    | @companyField c=5 dt=alp ds=25 dc=uc
 *     #4  | 3dlu  
 *     #5  | p    | &quot;Contact&quot;     h=L     |    | @&quot;contact Field&quot; c=5
 *     #6  | 9dlu  
 *     #7  | p    | -&quot;Propeller Info&quot; c=7 #-----------------
 *     #8  | 3dlu  
 *     #9  | p    | &quot;PTI [kW]&quot;            |    | @ptiField    |    | &quot;Power [kW]&quot; |    | @powerField dt=Dec ds=6
 *     #10 | 3dlu                                                    
 *     #11 | p    | &quot;R [mm]&quot;              |    | @radiusField |    | &quot;D [mm]&quot;     |    | @diameterField
 *     
 *    
 * </pre></code>
 *              <p>
 *              PanelBuilderFactoryTest.java <code><pre>
 * public class PanelBuilderFactoryTest {
 * 	private static Map initComponents() {
 * 		Map compMap = new HashMap();
 * 		compMap.put(&quot;companyField&quot;, new JTextField());
 * 		compMap.put(&quot;contact Field&quot;, new JTextField());
 * 		compMap.put(&quot;ptiField&quot;, new JTextField(8));
 * 		compMap.put(&quot;powerField&quot;, new JTextField(8));
 * 		compMap.put(&quot;radiusField&quot;, new JTextField(8));
 * 		compMap.put(&quot;diameterField&quot;, new JTextField(8));
 * 
 * 		return compMap;
 * 	}
 * 
 * 	public static void main(String[] args) {
 * 		SwingUtilities.invokeLater(new Runnable() {
 * 			public void run() {
 * 				try {
 * 					UIManager
 * 					        .setLookAndFeel(&quot;com.jgoodies.plaf.plastic.PlasticXPLookAndFeel&quot;);
 * 				} catch (Exception e) {
 * 					// Likely PlasticXP is not in the class path; ignore.
 * 				}
 * 
 * 				JFrame frame = new JFrame();
 * 				frame.setTitle(&quot;Panel Builder Factory Demo&quot;);
 * 				frame
 * 				        .setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
 * 
 * 				Map compMap = initComponents();
 * 
 * 				PanelBuilderFactory factory = new PanelBuilderFactory();
 * 
 * 				URL url = PanelBuilderFactoryTest.class
 * 				        .getResource(&quot;testForm.pls.txt&quot;);
 * 
 * 				PanelBuilder builder = factory.create(url, compMap);
 * 
 * 				JComponent panel = builder.getPanel();
 * 				panel
 * 				        .setBorder(com.jgoodies.forms.factories.Borders.DIALOG_BORDER);
 * 
 * 				frame.getContentPane().add(panel);
 * 				frame.pack();
 * 				frame.show();
 * 			}
 * 		});
 * 	}
 * }
 * </pre></code>
 * @see https://forms.dev.java.net/
 * @author Harish Krishnaswamy
 */
 
 /* Modifications: T0091 */
 
public class PanelBuilderFactory {
	/**
	 * This is a convenience method to get the configured JPanel right away. The
	 * returned panel has a dialog border around it.
	 */
	public static JPanel createPanel(URL url, Map<String, Object> compMap) {
		PanelBuilderFactory factory = new PanelBuilderFactory();

		PanelBuilder pBuilder = factory.create(url, compMap);

		JPanel panel = pBuilder.getPanel();

		panel.setBorder(Borders.DIALOG_BORDER);

		return panel;
	}

	/**
	 * This is a convenience method to get the configured JPanel right away. The
	 * returned panel has an empty border around it.
	 */
	public static JPanel createPanelWithEmptyBorder(URL url, Map<String, Object> compMap) {
		PanelBuilderFactory factory = new PanelBuilderFactory();

		PanelBuilder pBuilder = factory.create(url, compMap);

		JPanel panel = pBuilder.getPanel();

		panel.setBorder(Borders.EMPTY_BORDER);

		return panel;
	}

	/**
	 * Convenience method to a scrollable create panel.
	 */
	public static JScrollPane createScrollablePanel(URL url, Map<String, Object> compMap) {
		return new JScrollPane(createPanel(url, compMap));
	}

	public PanelBuilder create(URL plsUrl, Map<String, Object> componentMap) {
		try {
			PlsParser parser = new PlsParser(plsUrl.openStream());

			List<Map<String, Object>> cellLayout = parser.parse();

			FormLayout layout = new FormLayout(parser.getColLayoutSpec(),
			        parser.getRowLayoutSpec());

			PanelBuilder builder = new PanelBuilder(layout);

			populatePanel(builder, cellLayout, componentMap);

			return builder;
		} catch (Throwable t) {
			throw new RuntimeException("Unable to build panel from " + plsUrl,
			        t);
		}
	}

	private String trim(String str, String tStr) {
		str = str.trim();

		if (str.startsWith(tStr))
			str = str.substring(tStr.length());

		if (str.endsWith(tStr))
			str = str.substring(0, str.length() - tStr.length());

		return str;
	}

	private void populatePanel(PanelBuilder builder, List<Map<String, Object>> layout,
	        Map<String, Object> componentMap) {
		String id = null;
		CellConstraints constraints = new CellConstraints();

		try {
			for (int i = 0; i < layout.size(); i++) {
				Map<String, Object> cell = layout.get(i);

				configureCellConstraints(constraints, cell);

				Object type = cell.get(PlsParser.TYPE_KEY);
				id = trim((String) cell.get(PlsParser.ID_KEY), "\"");

				if (type.equals(PlsParser.SEPARATOR_TYPE))
					builder.addSeparator(id, constraints);

				else if (type.equals(PlsParser.LABEL_TYPE))
					builder.addLabel(id, constraints);

				else if (type.equals(PlsParser.CONTROL_TYPE))
					builder.add(getComponent(componentMap, id, cell),
					        constraints);
				else
					throw new RuntimeException("Illegal component type.");
			}
		} catch (Exception e) {
			throw new RuntimeException("Unable to add component to panel. ID: "
			        + id + " Cell(" + constraints.gridY + ", "
			        + constraints.gridX + ")", e);
		}
	}

	private void configureCellConstraints(CellConstraints constraints, Map<String, Object> cell) {
		int col = parseInteger(cell.get(PlsParser.COL_KEY));
		int row = parseInteger(cell.get(PlsParser.ROW_KEY));
		int cSpan = parseInteger(cell.get(PlsParser.CSPAN_KEY));
		int rSpan = parseInteger(cell.get(PlsParser.RSPAN_KEY));
		String hAlign = (String) cell.get(PlsParser.HALIGN_KEY);
		String vAlign = (String) cell.get(PlsParser.VALIGN_KEY);

		constraints.xywh(col, row, cSpan, rSpan, getAlignment(hAlign),
		        getAlignment(vAlign));
	}

	private Component getComponent(Map<String, Object> componentMap, String id, Map<String, Object> cell) {
		Component comp = (Component) componentMap.get(id);

		if (comp == null)
			throw new RuntimeException("Illegal component ID: " + id);

		if (comp instanceof JTextField) {
			JTextField field = (JTextField) comp;

			int dType = parseDataType(cell.get(PlsParser.DATA_TYPE_KEY));
			int dSize = parseInteger(cell.get(PlsParser.DATA_SIZE_KEY));
			boolean upperCase = parseBoolean(cell.get(PlsParser.DATA_CASE_KEY));

			if (dType > 0)
				field.setDocument(new WizardCustomDocument(dType, dSize,
				        upperCase));

			field.setColumns(dSize < 0 ? 0 : dSize);
		}

		return comp;
	}

	private boolean parseBoolean(Object obj) {
		if (obj == null)
			return false;

		String bStr = obj.toString();

		if (bStr.equals("uc") || bStr.equals("upper"))
			return true;
		else if (bStr.equals("lc") || bStr.equals("lower"))
			return false;

		throw new IllegalArgumentException("Invalid alignment " + bStr
		        + ". Must be one of: uc, upper, lc, lower.");
	}

	private int parseDataType(Object obj) {
		if (obj == null)
			return -1;

		String type = obj.toString().toLowerCase();

		if (type.equals("dec") || type.equals("decimal"))
			return WizardCustomDocument.DECIMAL_DATA;
		else if (type.equals("num") || type.equals("numeric"))
			return WizardCustomDocument.NUMERIC_DATA;
		else if (type.equals("alp") || type.equals("alpha"))
			return WizardCustomDocument.ALPHANUMERIC_DATA;
		else if (type.equals("dt") || type.equals("date"))
			return WizardCustomDocument.ALPHANUMERIC_DATE;
		else if (type.equals("ans") || type.equals("alphaNS"))
			return WizardCustomDocument.ALPHANUMERIC_NO_SPACE;
		else if (type.equals("uid") || type.equals("userId"))
			return WizardCustomDocument.USERID;
		else if (type.equals("cid") || type.equals("colId"))
			return WizardCustomDocument.COLLID;

		throw new IllegalArgumentException(
		        "Invalid alignment "
		                + type
		                + ". Must be one of: dec, decimal, num, numeric, alp, alpha, dt, date, "
		                + "ans, alphaNS, uid, userId, cid, colId.");
	}

	private int parseInteger(Object object) {
		if (object == null)
			return -1;

		return new Integer(object.toString()).intValue();
	}

	private CellConstraints.Alignment getAlignment(String nameOrAbbreviation) {
		if (nameOrAbbreviation == null)
			throw new IllegalArgumentException("Invalid alignment "
			        + nameOrAbbreviation
			        + ". Must be one of: left, center, right, top, bottom, "
			        + "fill, default, l, c, r, t, b, f, d.");

		String str = nameOrAbbreviation.toLowerCase();

		if (str.equals("d") || str.equals("default"))
			return CellConstraints.DEFAULT;
		else if (str.equals("f") || str.equals("fill"))
			return CellConstraints.FILL;
		else if (str.equals("c") || str.equals("center"))
			return CellConstraints.CENTER;
		else if (str.equals("l") || str.equals("left"))
			return CellConstraints.LEFT;
		else if (str.equals("r") || str.equals("right"))
			return CellConstraints.RIGHT;
		else if (str.equals("t") || str.equals("top"))
			return CellConstraints.TOP;
		else if (str.equals("b") || str.equals("bottom"))
			return CellConstraints.BOTTOM;
		else
			throw new IllegalArgumentException("Invalid alignment "
			        + nameOrAbbreviation
			        + ". Must be one of: left, center, right, top, bottom, "
			        + "fill, default, l, c, r, t, b, f, d.");
	}
	
	// T0111 - centralize use of CellConstraints
	public static Object createCellConstraints(int gridX, int gridY)
	{
		return new CellConstraints(gridX, gridY);
	}
}