/**
 */
package pythonast.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import pythonast.Arguments;
import pythonast.AsyncFunctionDef;
import pythonast.ExpressionBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.Stmt;
import pythonast.TypeParamBase;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Async Function Def</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getArgs <em>Args</em>}</li>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getDecorator_list <em>Decorator list</em>}</li>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getReturns <em>Returns</em>}</li>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getType_comment <em>Type comment</em>}</li>
 *   <li>{@link pythonast.impl.AsyncFunctionDefImpl#getType_params <em>Type params</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AsyncFunctionDefImpl extends StmtImpl implements AsyncFunctionDef {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The cached value of the '{@link #getArgs() <em>Args</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArgs()
	 * @generated
	 * @ordered
	 */
	protected Arguments args;

	/**
	 * The cached value of the '{@link #getBody() <em>Body</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBody()
	 * @generated
	 * @ordered
	 */
	protected EList<Stmt> body;

	/**
	 * The cached value of the '{@link #getDecorator_list() <em>Decorator list</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDecorator_list()
	 * @generated
	 * @ordered
	 */
	protected EList<ExpressionBase> decorator_list;

	/**
	 * The cached value of the '{@link #getReturns() <em>Returns</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReturns()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase returns;

	/**
	 * The default value of the '{@link #getType_comment() <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_comment()
	 * @generated
	 * @ordered
	 */
	protected static final String TYPE_COMMENT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getType_comment() <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_comment()
	 * @generated
	 * @ordered
	 */
	protected String type_comment = TYPE_COMMENT_EDEFAULT;

	/**
	 * The cached value of the '{@link #getType_params() <em>Type params</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_params()
	 * @generated
	 * @ordered
	 */
	protected EList<TypeParamBase> type_params;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AsyncFunctionDefImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getAsyncFunctionDef();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FUNCTION_DEF__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Arguments getArgs() {
		return args;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetArgs(Arguments newArgs, NotificationChain msgs) {
		Arguments oldArgs = args;
		args = newArgs;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FUNCTION_DEF__ARGS, oldArgs, newArgs);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setArgs(Arguments newArgs) {
		if (newArgs != args) {
			NotificationChain msgs = null;
			if (args != null)
				msgs = ((InternalEObject)args).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FUNCTION_DEF__ARGS, null, msgs);
			if (newArgs != null)
				msgs = ((InternalEObject)newArgs).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FUNCTION_DEF__ARGS, null, msgs);
			msgs = basicSetArgs(newArgs, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FUNCTION_DEF__ARGS, newArgs, newArgs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getBody() {
		if (body == null) {
			body = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.ASYNC_FUNCTION_DEF__BODY);
		}
		return body;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExpressionBase> getDecorator_list() {
		if (decorator_list == null) {
			decorator_list = new EObjectContainmentEList<ExpressionBase>(ExpressionBase.class, this, PythonastPackage.ASYNC_FUNCTION_DEF__DECORATOR_LIST);
		}
		return decorator_list;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getReturns() {
		return returns;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetReturns(ExpressionBase newReturns, NotificationChain msgs) {
		ExpressionBase oldReturns = returns;
		returns = newReturns;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS, oldReturns, newReturns);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReturns(ExpressionBase newReturns) {
		if (newReturns != returns) {
			NotificationChain msgs = null;
			if (returns != null)
				msgs = ((InternalEObject)returns).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS, null, msgs);
			if (newReturns != null)
				msgs = ((InternalEObject)newReturns).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS, null, msgs);
			msgs = basicSetReturns(newReturns, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS, newReturns, newReturns));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getType_comment() {
		return type_comment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType_comment(String newType_comment) {
		String oldType_comment = type_comment;
		type_comment = newType_comment;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_COMMENT, oldType_comment, type_comment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TypeParamBase> getType_params() {
		if (type_params == null) {
			type_params = new EObjectContainmentEList<TypeParamBase>(TypeParamBase.class, this, PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_PARAMS);
		}
		return type_params;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.ASYNC_FUNCTION_DEF__ARGS:
				return basicSetArgs(null, msgs);
			case PythonastPackage.ASYNC_FUNCTION_DEF__BODY:
				return ((InternalEList<?>)getBody()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ASYNC_FUNCTION_DEF__DECORATOR_LIST:
				return ((InternalEList<?>)getDecorator_list()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS:
				return basicSetReturns(null, msgs);
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_PARAMS:
				return ((InternalEList<?>)getType_params()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PythonastPackage.ASYNC_FUNCTION_DEF__NAME:
				return getName();
			case PythonastPackage.ASYNC_FUNCTION_DEF__ARGS:
				return getArgs();
			case PythonastPackage.ASYNC_FUNCTION_DEF__BODY:
				return getBody();
			case PythonastPackage.ASYNC_FUNCTION_DEF__DECORATOR_LIST:
				return getDecorator_list();
			case PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS:
				return getReturns();
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_COMMENT:
				return getType_comment();
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_PARAMS:
				return getType_params();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PythonastPackage.ASYNC_FUNCTION_DEF__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__ARGS:
				setArgs((Arguments)newValue);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__BODY:
				getBody().clear();
				getBody().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__DECORATOR_LIST:
				getDecorator_list().clear();
				getDecorator_list().addAll((Collection<? extends ExpressionBase>)newValue);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS:
				setReturns((ExpressionBase)newValue);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_COMMENT:
				setType_comment((String)newValue);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_PARAMS:
				getType_params().clear();
				getType_params().addAll((Collection<? extends TypeParamBase>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case PythonastPackage.ASYNC_FUNCTION_DEF__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__ARGS:
				setArgs((Arguments)null);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__BODY:
				getBody().clear();
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__DECORATOR_LIST:
				getDecorator_list().clear();
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS:
				setReturns((ExpressionBase)null);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_COMMENT:
				setType_comment(TYPE_COMMENT_EDEFAULT);
				return;
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_PARAMS:
				getType_params().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case PythonastPackage.ASYNC_FUNCTION_DEF__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.ASYNC_FUNCTION_DEF__ARGS:
				return args != null;
			case PythonastPackage.ASYNC_FUNCTION_DEF__BODY:
				return body != null && !body.isEmpty();
			case PythonastPackage.ASYNC_FUNCTION_DEF__DECORATOR_LIST:
				return decorator_list != null && !decorator_list.isEmpty();
			case PythonastPackage.ASYNC_FUNCTION_DEF__RETURNS:
				return returns != null;
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_COMMENT:
				return TYPE_COMMENT_EDEFAULT == null ? type_comment != null : !TYPE_COMMENT_EDEFAULT.equals(type_comment);
			case PythonastPackage.ASYNC_FUNCTION_DEF__TYPE_PARAMS:
				return type_params != null && !type_params.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == NamedElement.class) {
			switch (derivedFeatureID) {
				case PythonastPackage.ASYNC_FUNCTION_DEF__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == NamedElement.class) {
			switch (baseFeatureID) {
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.ASYNC_FUNCTION_DEF__NAME;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", type_comment: ");
		result.append(type_comment);
		result.append(')');
		return result.toString();
	}

} //AsyncFunctionDefImpl
