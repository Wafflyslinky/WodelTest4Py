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

import pythonast.AsyncFor;
import pythonast.ExpressionBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.Stmt;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Async For</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.AsyncForImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.AsyncForImpl#getTarget <em>Target</em>}</li>
 *   <li>{@link pythonast.impl.AsyncForImpl#getIter <em>Iter</em>}</li>
 *   <li>{@link pythonast.impl.AsyncForImpl#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.impl.AsyncForImpl#getOrelse <em>Orelse</em>}</li>
 *   <li>{@link pythonast.impl.AsyncForImpl#getType_comment <em>Type comment</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AsyncForImpl extends StmtImpl implements AsyncFor {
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
	 * The cached value of the '{@link #getTarget() <em>Target</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTarget()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase target;

	/**
	 * The cached value of the '{@link #getIter() <em>Iter</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIter()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase iter;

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
	 * The cached value of the '{@link #getOrelse() <em>Orelse</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrelse()
	 * @generated
	 * @ordered
	 */
	protected EList<Stmt> orelse;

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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AsyncForImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getAsyncFor();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FOR__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getTarget() {
		return target;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTarget(ExpressionBase newTarget, NotificationChain msgs) {
		ExpressionBase oldTarget = target;
		target = newTarget;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FOR__TARGET, oldTarget, newTarget);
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
	public void setTarget(ExpressionBase newTarget) {
		if (newTarget != target) {
			NotificationChain msgs = null;
			if (target != null)
				msgs = ((InternalEObject)target).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FOR__TARGET, null, msgs);
			if (newTarget != null)
				msgs = ((InternalEObject)newTarget).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FOR__TARGET, null, msgs);
			msgs = basicSetTarget(newTarget, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FOR__TARGET, newTarget, newTarget));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getIter() {
		return iter;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetIter(ExpressionBase newIter, NotificationChain msgs) {
		ExpressionBase oldIter = iter;
		iter = newIter;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FOR__ITER, oldIter, newIter);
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
	public void setIter(ExpressionBase newIter) {
		if (newIter != iter) {
			NotificationChain msgs = null;
			if (iter != null)
				msgs = ((InternalEObject)iter).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FOR__ITER, null, msgs);
			if (newIter != null)
				msgs = ((InternalEObject)newIter).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ASYNC_FOR__ITER, null, msgs);
			msgs = basicSetIter(newIter, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FOR__ITER, newIter, newIter));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getBody() {
		if (body == null) {
			body = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.ASYNC_FOR__BODY);
		}
		return body;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getOrelse() {
		if (orelse == null) {
			orelse = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.ASYNC_FOR__ORELSE);
		}
		return orelse;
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_FOR__TYPE_COMMENT, oldType_comment, type_comment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.ASYNC_FOR__TARGET:
				return basicSetTarget(null, msgs);
			case PythonastPackage.ASYNC_FOR__ITER:
				return basicSetIter(null, msgs);
			case PythonastPackage.ASYNC_FOR__BODY:
				return ((InternalEList<?>)getBody()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ASYNC_FOR__ORELSE:
				return ((InternalEList<?>)getOrelse()).basicRemove(otherEnd, msgs);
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
			case PythonastPackage.ASYNC_FOR__NAME:
				return getName();
			case PythonastPackage.ASYNC_FOR__TARGET:
				return getTarget();
			case PythonastPackage.ASYNC_FOR__ITER:
				return getIter();
			case PythonastPackage.ASYNC_FOR__BODY:
				return getBody();
			case PythonastPackage.ASYNC_FOR__ORELSE:
				return getOrelse();
			case PythonastPackage.ASYNC_FOR__TYPE_COMMENT:
				return getType_comment();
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
			case PythonastPackage.ASYNC_FOR__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.ASYNC_FOR__TARGET:
				setTarget((ExpressionBase)newValue);
				return;
			case PythonastPackage.ASYNC_FOR__ITER:
				setIter((ExpressionBase)newValue);
				return;
			case PythonastPackage.ASYNC_FOR__BODY:
				getBody().clear();
				getBody().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.ASYNC_FOR__ORELSE:
				getOrelse().clear();
				getOrelse().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.ASYNC_FOR__TYPE_COMMENT:
				setType_comment((String)newValue);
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
			case PythonastPackage.ASYNC_FOR__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.ASYNC_FOR__TARGET:
				setTarget((ExpressionBase)null);
				return;
			case PythonastPackage.ASYNC_FOR__ITER:
				setIter((ExpressionBase)null);
				return;
			case PythonastPackage.ASYNC_FOR__BODY:
				getBody().clear();
				return;
			case PythonastPackage.ASYNC_FOR__ORELSE:
				getOrelse().clear();
				return;
			case PythonastPackage.ASYNC_FOR__TYPE_COMMENT:
				setType_comment(TYPE_COMMENT_EDEFAULT);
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
			case PythonastPackage.ASYNC_FOR__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.ASYNC_FOR__TARGET:
				return target != null;
			case PythonastPackage.ASYNC_FOR__ITER:
				return iter != null;
			case PythonastPackage.ASYNC_FOR__BODY:
				return body != null && !body.isEmpty();
			case PythonastPackage.ASYNC_FOR__ORELSE:
				return orelse != null && !orelse.isEmpty();
			case PythonastPackage.ASYNC_FOR__TYPE_COMMENT:
				return TYPE_COMMENT_EDEFAULT == null ? type_comment != null : !TYPE_COMMENT_EDEFAULT.equals(type_comment);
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
				case PythonastPackage.ASYNC_FOR__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.ASYNC_FOR__NAME;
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

} //AsyncForImpl
