/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Function Def</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.FunctionDef#getArgs <em>Args</em>}</li>
 *   <li>{@link pythonast.FunctionDef#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.FunctionDef#getDecorator_list <em>Decorator list</em>}</li>
 *   <li>{@link pythonast.FunctionDef#getReturns <em>Returns</em>}</li>
 *   <li>{@link pythonast.FunctionDef#getType_comment <em>Type comment</em>}</li>
 *   <li>{@link pythonast.FunctionDef#getType_params <em>Type params</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getFunctionDef()
 * @model
 * @generated
 */
public interface FunctionDef extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Args</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Args</em>' containment reference.
	 * @see #setArgs(Arguments)
	 * @see pythonast.PythonastPackage#getFunctionDef_Args()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Arguments getArgs();

	/**
	 * Sets the value of the '{@link pythonast.FunctionDef#getArgs <em>Args</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Args</em>' containment reference.
	 * @see #getArgs()
	 * @generated
	 */
	void setArgs(Arguments value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getFunctionDef_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

	/**
	 * Returns the value of the '<em><b>Decorator list</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Decorator list</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getFunctionDef_Decorator_list()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getDecorator_list();

	/**
	 * Returns the value of the '<em><b>Returns</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Returns</em>' containment reference.
	 * @see #setReturns(ExpressionBase)
	 * @see pythonast.PythonastPackage#getFunctionDef_Returns()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getReturns();

	/**
	 * Sets the value of the '{@link pythonast.FunctionDef#getReturns <em>Returns</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Returns</em>' containment reference.
	 * @see #getReturns()
	 * @generated
	 */
	void setReturns(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type comment</em>' attribute.
	 * @see #setType_comment(String)
	 * @see pythonast.PythonastPackage#getFunctionDef_Type_comment()
	 * @model
	 * @generated
	 */
	String getType_comment();

	/**
	 * Sets the value of the '{@link pythonast.FunctionDef#getType_comment <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type comment</em>' attribute.
	 * @see #getType_comment()
	 * @generated
	 */
	void setType_comment(String value);

	/**
	 * Returns the value of the '<em><b>Type params</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.TypeParamBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type params</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getFunctionDef_Type_params()
	 * @model containment="true"
	 * @generated
	 */
	EList<TypeParamBase> getType_params();

} // FunctionDef
