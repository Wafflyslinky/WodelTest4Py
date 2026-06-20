/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Alias</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Alias#getNameText <em>Name Text</em>}</li>
 *   <li>{@link pythonast.Alias#getAsname <em>Asname</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getAlias()
 * @model
 * @generated
 */
public interface Alias extends AST, NamedElement {
	/**
	 * Returns the value of the '<em><b>Name Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name Text</em>' attribute.
	 * @see #setNameText(String)
	 * @see pythonast.PythonastPackage#getAlias_NameText()
	 * @model required="true"
	 * @generated
	 */
	String getNameText();

	/**
	 * Sets the value of the '{@link pythonast.Alias#getNameText <em>Name Text</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name Text</em>' attribute.
	 * @see #getNameText()
	 * @generated
	 */
	void setNameText(String value);

	/**
	 * Returns the value of the '<em><b>Asname</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Asname</em>' attribute.
	 * @see #setAsname(String)
	 * @see pythonast.PythonastPackage#getAlias_Asname()
	 * @model
	 * @generated
	 */
	String getAsname();

	/**
	 * Sets the value of the '{@link pythonast.Alias#getAsname <em>Asname</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Asname</em>' attribute.
	 * @see #getAsname()
	 * @generated
	 */
	void setAsname(String value);

} // Alias
