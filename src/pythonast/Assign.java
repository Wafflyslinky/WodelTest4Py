/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Assign</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Assign#getTargets <em>Targets</em>}</li>
 *   <li>{@link pythonast.Assign#getValue <em>Value</em>}</li>
 *   <li>{@link pythonast.Assign#getType_comment <em>Type comment</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getAssign()
 * @model
 * @generated
 */
public interface Assign extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Targets</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Targets</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getAssign_Targets()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getTargets();

	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAssign_Value()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.Assign#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type comment</em>' attribute.
	 * @see #setType_comment(String)
	 * @see pythonast.PythonastPackage#getAssign_Type_comment()
	 * @model
	 * @generated
	 */
	String getType_comment();

	/**
	 * Sets the value of the '{@link pythonast.Assign#getType_comment <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type comment</em>' attribute.
	 * @see #getType_comment()
	 * @generated
	 */
	void setType_comment(String value);

} // Assign
