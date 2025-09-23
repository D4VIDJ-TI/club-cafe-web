// validation.js - Validações do Caféina Club
document.addEventListener('DOMContentLoaded', function() {
    console.log('Validation.js carregado!');
    
    // Validação de formulários
    const forms = document.querySelectorAll('form');
    
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            if (!validarFormulario(this)) {
                e.preventDefault();
                mostrarErro('Por favor, corrija os erros antes de enviar.');
            }
        });
    });
    
    // Validação em tempo real
    const inputs = document.querySelectorAll('input[required], textarea[required], select[required]');
    
    inputs.forEach(input => {
        input.addEventListener('blur', function() {
            validarCampo(this);
        });
        
        input.addEventListener('input', function() {
            if (this.checkValidity()) {
                this.classList.remove('is-invalid');
                this.classList.add('is-valid');
            }
        });
    });
    
    // Função de validação de formulário
    function validarFormulario(form) {
        let valido = true;
        const campos = form.querySelectorAll('input[required], textarea[required], select[required]');
        
        campos.forEach(campo => {
            if (!validarCampo(campo)) {
                valido = false;
            }
        });
        
        return valido;
    }
    
    // Função de validação individual de campo
    function validarCampo(campo) {
        if (campo.checkValidity()) {
            campo.classList.remove('is-invalid');
            campo.classList.add('is-valid');
            return true;
        } else {
            campo.classList.remove('is-valid');
            campo.classList.add('is-invalid');
            return false;
        }
    }
    
    // Função para mostrar mensagens de erro
    function mostrarErro(mensagem) {
        // Remove alertas existentes
        const alertasExistentes = document.querySelectorAll('.alert-custom');
        alertasExistentes.forEach(alerta => alerta.remove());
        
        // Cria novo alerta
        const alerta = document.createElement('div');
        alerta.className = 'alert alert-danger alert-custom';
        alerta.innerHTML = `
            <i class="fas fa-exclamation-triangle me-2"></i>
            ${mensagem}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        `;
        
        // Insere no topo da página
        const container = document.querySelector('.container');
        if (container) {
            container.insertBefore(alerta, container.firstChild);
            
            // Rola até o alerta
            alerta.scrollIntoView({ behavior: 'smooth', block: 'center' });
        }
    }
    
    // Validação específica para email
    function validarEmail(email) {
        const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return regex.test(email);
    }
    
    // Validação específica para telefone
    function validarTelefone(telefone) {
        const regex = /^\([1-9]{2}\) (?:[2-8]|9[1-9])[0-9]{3}-[0-9]{4}$/;
        return regex.test(telefone);
    }
    
    // Formatação de telefone
    function formatarTelefone(input) {
        let valor = input.value.replace(/\D/g, '');
        
        if (valor.length === 11) {
            input.value = `(${valor.substring(0,2)}) ${valor.substring(2,7)}-${valor.substring(7)}`;
        } else if (valor.length === 10) {
            input.value = `(${valor.substring(0,2)}) ${valor.substring(2,6)}-${valor.substring(6)}`;
        }
    }
    
    // Aplica formatação de telefone em tempo real
    const telefoneInputs = document.querySelectorAll('input[type="tel"]');
    telefoneInputs.forEach(input => {
        input.addEventListener('input', function() {
            formatarTelefone(this);
        });
    });
});
