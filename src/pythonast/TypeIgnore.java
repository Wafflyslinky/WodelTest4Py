/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Type Ignore</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.TypeIgnore#getLinenoty <em>Linenoty</em>}</li>
 *   <li>{@link pythonast.TypeIgnore#getTag <em>Tag</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTypeIgnore()
 * @model
 * @generated
 */
public interface TypeIgnore extends AST, NamedElement {
	/**
	 * Returns the value of the '<em><b>Linenoty</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Linenoty</em>' attribute.
	 * @see #setLinenoty(int)
	 * @see pythonast.PythonastPackage#getTypeIgnore_Linenoty()
	 * @model required="true"
	 * @generated
	 */
	int getLinenoty();

	/**
	 * Sets the value of the '{@link pythonast.TypeIgnore#getLinenoty <em>Linenoty</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Linenoty</em>' attribute.
	 * @see #getLinenoty()
	 * @generated
	 */
	void setLinenoty(int value);

	/**
	 * Returns the value of the '<em><b>Tag</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Tag</em>' attribute.
	 * @see #setTag(String)
	 * @see pythonast.PythonastPackage#getTypeIgnore_Tag()
	 * @model required="true"
	 * @generated
	 */
	String getTag();

	/**
	 * Sets the value of the '{@link pythonast.TypeIgnore#getTag <em>Tag</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Tag</em>' attribute.
	 * @see #getTag()
	 * @generated
	 */
	void setTag(String value);

} // TypeIgnore
