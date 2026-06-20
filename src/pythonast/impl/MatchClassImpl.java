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

import org.eclipse.emf.ecore.util.EDataTypeEList;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import pythonast.ExpressionBase;
import pythonast.MatchClass;
import pythonast.NamedElement;
import pythonast.PatternBase;
import pythonast.PythonastPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Match Class</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.MatchClassImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.MatchClassImpl#getCls <em>Cls</em>}</li>
 *   <li>{@link pythonast.impl.MatchClassImpl#getPatterns <em>Patterns</em>}</li>
 *   <li>{@link pythonast.impl.MatchClassImpl#getKwd_attrs <em>Kwd attrs</em>}</li>
 *   <li>{@link pythonast.impl.MatchClassImpl#getKwd_patterns <em>Kwd patterns</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MatchClassImpl extends PatternBaseImpl implements MatchClass {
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
	 * The cached value of the '{@link #getCls() <em>Cls</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCls()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase cls;

	/**
	 * The cached value of the '{@link #getPatterns() <em>Patterns</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPatterns()
	 * @generated
	 * @ordered
	 */
	protected EList<PatternBase> patterns;

	/**
	 * The cached value of the '{@link #getKwd_attrs() <em>Kwd attrs</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKwd_attrs()
	 * @generated
	 * @ordered
	 */
	protected EList<String> kwd_attrs;

	/**
	 * The cached value of the '{@link #getKwd_patterns() <em>Kwd patterns</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKwd_patterns()
	 * @generated
	 * @ordered
	 */
	protected EList<PatternBase> kwd_patterns;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MatchClassImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getMatchClass();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.MATCH_CLASS__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getCls() {
		return cls;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCls(ExpressionBase newCls, NotificationChain msgs) {
		ExpressionBase oldCls = cls;
		cls = newCls;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.MATCH_CLASS__CLS, oldCls, newCls);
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
	public void setCls(ExpressionBase newCls) {
		if (newCls != cls) {
			NotificationChain msgs = null;
			if (cls != null)
				msgs = ((InternalEObject)cls).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.MATCH_CLASS__CLS, null, msgs);
			if (newCls != null)
				msgs = ((InternalEObject)newCls).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.MATCH_CLASS__CLS, null, msgs);
			msgs = basicSetCls(newCls, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.MATCH_CLASS__CLS, newCls, newCls));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PatternBase> getPatterns() {
		if (patterns == null) {
			patterns = new EObjectContainmentEList<PatternBase>(PatternBase.class, this, PythonastPackage.MATCH_CLASS__PATTERNS);
		}
		return patterns;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<String> getKwd_attrs() {
		if (kwd_attrs == null) {
			kwd_attrs = new EDataTypeEList<String>(String.class, this, PythonastPackage.MATCH_CLASS__KWD_ATTRS);
		}
		return kwd_attrs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PatternBase> getKwd_patterns() {
		if (kwd_patterns == null) {
			kwd_patterns = new EObjectContainmentEList<PatternBase>(PatternBase.class, this, PythonastPackage.MATCH_CLASS__KWD_PATTERNS);
		}
		return kwd_patterns;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.MATCH_CLASS__CLS:
				return basicSetCls(null, msgs);
			case PythonastPackage.MATCH_CLASS__PATTERNS:
				return ((InternalEList<?>)getPatterns()).basicRemove(otherEnd, msgs);
			case PythonastPackage.MATCH_CLASS__KWD_PATTERNS:
				return ((InternalEList<?>)getKwd_patterns()).basicRemove(otherEnd, msgs);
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
			case PythonastPackage.MATCH_CLASS__NAME:
				return getName();
			case PythonastPackage.MATCH_CLASS__CLS:
				return getCls();
			case PythonastPackage.MATCH_CLASS__PATTERNS:
				return getPatterns();
			case PythonastPackage.MATCH_CLASS__KWD_ATTRS:
				return getKwd_attrs();
			case PythonastPackage.MATCH_CLASS__KWD_PATTERNS:
				return getKwd_patterns();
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
			case PythonastPackage.MATCH_CLASS__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.MATCH_CLASS__CLS:
				setCls((ExpressionBase)newValue);
				return;
			case PythonastPackage.MATCH_CLASS__PATTERNS:
				getPatterns().clear();
				getPatterns().addAll((Collection<? extends PatternBase>)newValue);
				return;
			case PythonastPackage.MATCH_CLASS__KWD_ATTRS:
				getKwd_attrs().clear();
				getKwd_attrs().addAll((Collection<? extends String>)newValue);
				return;
			case PythonastPackage.MATCH_CLASS__KWD_PATTERNS:
				getKwd_patterns().clear();
				getKwd_patterns().addAll((Collection<? extends PatternBase>)newValue);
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
			case PythonastPackage.MATCH_CLASS__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.MATCH_CLASS__CLS:
				setCls((ExpressionBase)null);
				return;
			case PythonastPackage.MATCH_CLASS__PATTERNS:
				getPatterns().clear();
				return;
			case PythonastPackage.MATCH_CLASS__KWD_ATTRS:
				getKwd_attrs().clear();
				return;
			case PythonastPackage.MATCH_CLASS__KWD_PATTERNS:
				getKwd_patterns().clear();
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
			case PythonastPackage.MATCH_CLASS__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.MATCH_CLASS__CLS:
				return cls != null;
			case PythonastPackage.MATCH_CLASS__PATTERNS:
				return patterns != null && !patterns.isEmpty();
			case PythonastPackage.MATCH_CLASS__KWD_ATTRS:
				return kwd_attrs != null && !kwd_attrs.isEmpty();
			case PythonastPackage.MATCH_CLASS__KWD_PATTERNS:
				return kwd_patterns != null && !kwd_patterns.isEmpty();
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
				case PythonastPackage.MATCH_CLASS__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.MATCH_CLASS__NAME;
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
		result.append(", kwd_attrs: ");
		result.append(kwd_attrs);
		result.append(')');
		return result.toString();
	}

} //MatchClassImpl
