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

import pythonast.Comprehension;
import pythonast.ExpressionBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Comprehension</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.ComprehensionImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.ComprehensionImpl#getTarget <em>Target</em>}</li>
 *   <li>{@link pythonast.impl.ComprehensionImpl#getIter <em>Iter</em>}</li>
 *   <li>{@link pythonast.impl.ComprehensionImpl#getIfs <em>Ifs</em>}</li>
 *   <li>{@link pythonast.impl.ComprehensionImpl#getIs_async <em>Is async</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComprehensionImpl extends ASTImpl implements Comprehension {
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
	 * The cached value of the '{@link #getIfs() <em>Ifs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIfs()
	 * @generated
	 * @ordered
	 */
	protected EList<ExpressionBase> ifs;

	/**
	 * The default value of the '{@link #getIs_async() <em>Is async</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIs_async()
	 * @generated
	 * @ordered
	 */
	protected static final int IS_ASYNC_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getIs_async() <em>Is async</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIs_async()
	 * @generated
	 * @ordered
	 */
	protected int is_async = IS_ASYNC_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComprehensionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getComprehension();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.COMPREHENSION__NAME, oldName, name));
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
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.COMPREHENSION__TARGET, oldTarget, newTarget);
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
				msgs = ((InternalEObject)target).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.COMPREHENSION__TARGET, null, msgs);
			if (newTarget != null)
				msgs = ((InternalEObject)newTarget).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.COMPREHENSION__TARGET, null, msgs);
			msgs = basicSetTarget(newTarget, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.COMPREHENSION__TARGET, newTarget, newTarget));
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
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.COMPREHENSION__ITER, oldIter, newIter);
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
				msgs = ((InternalEObject)iter).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.COMPREHENSION__ITER, null, msgs);
			if (newIter != null)
				msgs = ((InternalEObject)newIter).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.COMPREHENSION__ITER, null, msgs);
			msgs = basicSetIter(newIter, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.COMPREHENSION__ITER, newIter, newIter));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExpressionBase> getIfs() {
		if (ifs == null) {
			ifs = new EObjectContainmentEList<ExpressionBase>(ExpressionBase.class, this, PythonastPackage.COMPREHENSION__IFS);
		}
		return ifs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getIs_async() {
		return is_async;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIs_async(int newIs_async) {
		int oldIs_async = is_async;
		is_async = newIs_async;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.COMPREHENSION__IS_ASYNC, oldIs_async, is_async));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.COMPREHENSION__TARGET:
				return basicSetTarget(null, msgs);
			case PythonastPackage.COMPREHENSION__ITER:
				return basicSetIter(null, msgs);
			case PythonastPackage.COMPREHENSION__IFS:
				return ((InternalEList<?>)getIfs()).basicRemove(otherEnd, msgs);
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
			case PythonastPackage.COMPREHENSION__NAME:
				return getName();
			case PythonastPackage.COMPREHENSION__TARGET:
				return getTarget();
			case PythonastPackage.COMPREHENSION__ITER:
				return getIter();
			case PythonastPackage.COMPREHENSION__IFS:
				return getIfs();
			case PythonastPackage.COMPREHENSION__IS_ASYNC:
				return getIs_async();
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
			case PythonastPackage.COMPREHENSION__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.COMPREHENSION__TARGET:
				setTarget((ExpressionBase)newValue);
				return;
			case PythonastPackage.COMPREHENSION__ITER:
				setIter((ExpressionBase)newValue);
				return;
			case PythonastPackage.COMPREHENSION__IFS:
				getIfs().clear();
				getIfs().addAll((Collection<? extends ExpressionBase>)newValue);
				return;
			case PythonastPackage.COMPREHENSION__IS_ASYNC:
				setIs_async((Integer)newValue);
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
			case PythonastPackage.COMPREHENSION__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.COMPREHENSION__TARGET:
				setTarget((ExpressionBase)null);
				return;
			case PythonastPackage.COMPREHENSION__ITER:
				setIter((ExpressionBase)null);
				return;
			case PythonastPackage.COMPREHENSION__IFS:
				getIfs().clear();
				return;
			case PythonastPackage.COMPREHENSION__IS_ASYNC:
				setIs_async(IS_ASYNC_EDEFAULT);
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
			case PythonastPackage.COMPREHENSION__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.COMPREHENSION__TARGET:
				return target != null;
			case PythonastPackage.COMPREHENSION__ITER:
				return iter != null;
			case PythonastPackage.COMPREHENSION__IFS:
				return ifs != null && !ifs.isEmpty();
			case PythonastPackage.COMPREHENSION__IS_ASYNC:
				return is_async != IS_ASYNC_EDEFAULT;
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
				case PythonastPackage.COMPREHENSION__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.COMPREHENSION__NAME;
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
		result.append(", is_async: ");
		result.append(is_async);
		result.append(')');
		return result.toString();
	}

} //ComprehensionImpl
