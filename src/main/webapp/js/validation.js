/**
 * Student Task Management System — Client-side Form Validation
 *
 * Provides lightweight validation for task creation, editing,
 * and registration forms before submission.
 */

(function () {
    'use strict';

    /* ------------------------------------------------------------------ *
     *  Helpers
     * ------------------------------------------------------------------ */

    function showError(field, message) {
        clearError(field);
        var err = document.createElement('span');
        err.className = 'field-error';
        err.style.cssText = 'color:#721c24;font-size:0.8rem;display:block;margin-top:-14px;margin-bottom:10px;';
        err.textContent = message;
        field.insertAdjacentElement('afterend', err);
        field.style.borderColor = '#dc3545';
    }

    function clearError(field) {
        field.style.borderColor = '';
        var next = field.nextElementSibling;
        if (next && next.classList.contains('field-error')) {
            next.remove();
        }
    }

    function isBlank(value) {
        return !value || value.trim().length === 0;
    }

    /* ------------------------------------------------------------------ *
     *  Task form validation (create & edit)
     * ------------------------------------------------------------------ */

    function validateTaskForm(form) {
        var valid = true;

        var title = form.querySelector('[name="title"]');
        if (title) {
            clearError(title);
            if (isBlank(title.value)) {
                showError(title, 'Title is required.');
                valid = false;
            } else if (title.value.trim().length > 200) {
                showError(title, 'Title must be 200 characters or fewer.');
                valid = false;
            }
        }

        var dueDate = form.querySelector('[name="dueDate"]');
        if (dueDate) {
            clearError(dueDate);
            if (isBlank(dueDate.value)) {
                showError(dueDate, 'Due date is required.');
                valid = false;
            } else {
                var selected = new Date(dueDate.value);
                if (isNaN(selected.getTime())) {
                    showError(dueDate, 'Please enter a valid date and time.');
                    valid = false;
                }
            }
        }

        var priority = form.querySelector('[name="priority"]');
        if (priority) {
            clearError(priority);
            if (!priority.value) {
                showError(priority, 'Please select a priority level.');
                valid = false;
            }
        }

        return valid;
    }

    /* ------------------------------------------------------------------ *
     *  Registration form validation
     * ------------------------------------------------------------------ */

    function validateRegisterForm(form) {
        var valid = true;

        var fullName = form.querySelector('[name="fullName"]');
        if (fullName) {
            clearError(fullName);
            if (isBlank(fullName.value)) {
                showError(fullName, 'Full name is required.');
                valid = false;
            }
        }

        var email = form.querySelector('[name="universityEmail"]');
        if (email) {
            clearError(email);
            var emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (isBlank(email.value)) {
                showError(email, 'University email is required.');
                valid = false;
            } else if (!emailPattern.test(email.value.trim())) {
                showError(email, 'Please enter a valid email address.');
                valid = false;
            }
        }

        var password = form.querySelector('[name="password"]');
        if (password) {
            clearError(password);
            if (isBlank(password.value)) {
                showError(password, 'Password is required.');
                valid = false;
            } else if (password.value.length < 8) {
                showError(password, 'Password must be at least 8 characters.');
                valid = false;
            }
        }

        return valid;
    }

    /* ------------------------------------------------------------------ *
     *  Bind validation on DOMContentLoaded
     * ------------------------------------------------------------------ */

    document.addEventListener('DOMContentLoaded', function () {
        /* Task forms */
        var taskForms = document.querySelectorAll('form[data-validate="task"]');
        taskForms.forEach(function (form) {
            form.addEventListener('submit', function (e) {
                if (!validateTaskForm(form)) {
                    e.preventDefault();
                }
            });
        });

        /* Registration form */
        var registerForm = document.querySelector('form[data-validate="register"]');
        if (registerForm) {
            registerForm.addEventListener('submit', function (e) {
                if (!validateRegisterForm(registerForm)) {
                    e.preventDefault();
                }
            });
        }

        /* Delete confirmation */
        var deleteForms = document.querySelectorAll('form[data-confirm]');
        deleteForms.forEach(function (form) {
            form.addEventListener('submit', function (e) {
                var msg = form.getAttribute('data-confirm') || 'Are you sure?';
                if (!window.confirm(msg)) {
                    e.preventDefault();
                }
            });
        });
    });

})();
