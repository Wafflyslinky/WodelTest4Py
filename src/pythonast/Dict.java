/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dict</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Dict#getKeys <em>Keys</em>}</li>
 *   <li>{@link pythonast.Dict#getValues <em>Values</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getDict()
 * @model
 * @generated
 */
public interface Dict extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Keys</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Keys</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getDict_Keys()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getKeys();

	/**
	 * Returns the value of the '<em><b>Values</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Values</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getDict_Values()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getValues();

} // Dict
