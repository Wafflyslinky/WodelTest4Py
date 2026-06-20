/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>With</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.With#getItems <em>Items</em>}</li>
 *   <li>{@link pythonast.With#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.With#getType_comment <em>Type comment</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getWith()
 * @model
 * @generated
 */
public interface With extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Items</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.WithItem}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Items</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getWith_Items()
	 * @model containment="true"
	 * @generated
	 */
	EList<WithItem> getItems();

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getWith_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

	/**
	 * Returns the value of the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type comment</em>' attribute.
	 * @see #setType_comment(String)
	 * @see pythonast.PythonastPackage#getWith_Type_comment()
	 * @model
	 * @generated
	 */
	String getType_comment();

	/**
	 * Sets the value of the '{@link pythonast.With#getType_comment <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type comment</em>' attribute.
	 * @see #getType_comment()
	 * @generated
	 */
	void setType_comment(String value);

} // With
