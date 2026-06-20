/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Template Str</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.TemplateStr#getValues <em>Values</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTemplateStr()
 * @model
 * @generated
 */
public interface TemplateStr extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Values</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Values</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTemplateStr_Values()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getValues();

} // TemplateStr
