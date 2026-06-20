/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Type Alias</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.TypeAlias#getNameExpr <em>Name Expr</em>}</li>
 *   <li>{@link pythonast.TypeAlias#getType_params <em>Type params</em>}</li>
 *   <li>{@link pythonast.TypeAlias#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTypeAlias()
 * @model
 * @generated
 */
public interface TypeAlias extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Name Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name Expr</em>' containment reference.
	 * @see #setNameExpr(ExpressionBase)
	 * @see pythonast.PythonastPackage#getTypeAlias_NameExpr()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getNameExpr();

	/**
	 * Sets the value of the '{@link pythonast.TypeAlias#getNameExpr <em>Name Expr</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name Expr</em>' containment reference.
	 * @see #getNameExpr()
	 * @generated
	 */
	void setNameExpr(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Type params</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.TypeParamBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type params</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTypeAlias_Type_params()
	 * @model containment="true"
	 * @generated
	 */
	EList<TypeParamBase> getType_params();

	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getTypeAlias_Value()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.TypeAlias#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

} // TypeAlias
