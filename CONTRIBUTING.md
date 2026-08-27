# Contributing to Disease Risk Estimator

Thank you for your interest in contributing! This document provides guidelines and instructions.

## Code of Conduct

Be respectful, inclusive, and professional in all interactions.

## Getting Started

1. **Fork the repository**
   ```bash
   click "Fork" button on GitHub
   ```

2. **Clone your fork**
   ```bash
   git clone https://github.com/YOUR_USERNAME/disease-risk-estimator.git
   cd disease-risk-estimator
   ```

3. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

4. **Set up development environment**
   ```bash
   # Backend
   mvn clean install
   
   # Frontend
   cd frontend
   npm install
   ```

## Development Workflow

### Backend Development

1. **Code Style**
   - Follow Google Java Style Guide
   - Use meaningful variable names
   - Add JavaDoc comments for public methods
   - Keep methods focused (single responsibility)

2. **Testing**
   ```bash
   mvn test
   ```

3. **Building**
   ```bash
   mvn clean package
   ```

### Frontend Development

1. **Code Style**
   - Use TypeScript (no any types without justification)
   - Follow Airbnb React Style Guide
   - Use functional components with hooks
   - Keep components small and reusable

2. **Testing**
   ```bash
   cd frontend
   npm test
   ```

3. **Building**
   ```bash
   npm run build
   ```

## Commit Guidelines

### Commit Messages

Use semantic commit messages:

```
<type>(<scope>): <subject>

<body>

<footer>
```

**Types:**
- `feat:` New feature
- `fix:` Bug fix
- `docs:` Documentation
- `style:` Code style (no functional change)
- `refactor:` Code refactoring
- `test:` Adding tests
- `chore:` Build, dependency updates

**Examples:**
```
feat(auth): Add JWT token refresh endpoint
fix(patient): Validate age input range
docs(api): Update endpoint documentation
refactor(risk): Simplify disease calculation logic
```

## Pull Request Process

1. **Before Submitting**
   - Update documentation
   - Add/update tests
   - Run linters and formatters
   - Test locally

2. **Create Pull Request**
   - Use descriptive title
   - Reference related issues
   - Provide clear description of changes
   - Include screenshots if UI changes

3. **PR Template**
   ```markdown
   ## Description
   Brief description of changes
   
   ## Type of Change
   - [ ] New feature
   - [ ] Bug fix
   - [ ] Documentation
   
   ## Related Issues
   Fixes #(issue number)
   
   ## Testing
   Steps to test the changes
   
   ## Checklist
   - [ ] Code follows style guidelines
   - [ ] Self-review completed
   - [ ] Comments added for complex logic
   - [ ] Documentation updated
   - [ ] Tests added/updated
   - [ ] All tests passing
   ```

## Areas for Contribution

### High Priority
- [ ] Advanced ML algorithms
- [ ] Mobile app (React Native)
- [ ] Performance optimizations
- [ ] Security enhancements

### Medium Priority
- [ ] PDF report generation
- [ ] Email notifications
- [ ] Data visualization improvements
- [ ] API documentation

### Low Priority
- [ ] UI/UX improvements
- [ ] Internationalization
- [ ] Additional disease types
- [ ] Mobile-responsive design

## Bug Reports

Use GitHub Issues with the following template:

```markdown
## Description
Clear description of the bug

## Steps to Reproduce
1. Step 1
2. Step 2
3. Step 3

## Expected Behavior
What should happen

## Actual Behavior
What actually happens

## Screenshots/Logs
Attach relevant screenshots or error logs

## Environment
- OS: [e.g., Windows, macOS, Linux]
- Browser: [e.g., Chrome, Firefox]
- Backend Version: [commit hash]
- Frontend Version: [commit hash]
```

## Feature Requests

Use GitHub Issues with the following template:

```markdown
## Description
Clear description of the feature

## Motivation
Why this feature is needed

## Proposed Solution
How it should work

## Alternatives Considered
Other approaches

## Additional Context
Any other relevant information
```

## Code Review Process

1. **Automated Checks**
   - Tests must pass
   - Code coverage maintained/improved
   - No security vulnerabilities

2. **Manual Review**
   - Code quality assessment
   - Architecture fit
   - Documentation quality
   - Performance implications

3. **Approval**
   - At least 2 approvals required
   - All discussions resolved
   - Status checks passing

## Documentation

### When to Update
- New features: Update README, API docs, SCHEMA if applicable
- Bug fixes: Update changelog
- API changes: Update API documentation and examples
- Configuration: Update configuration guide

### Documentation Files
- `README.md` - Project overview
- `QUICKSTART.md` - Getting started guide
- `SCHEMA.md` - Database schema
- `CHANGELOG.md` - Version history
- `API.md` - API documentation (if exists)

## Development Tips

### Debugging Backend
```bash
# Enable debug logging
logging.level.com.disease.estimator=DEBUG

# Connect IDE debugger to port 5005
JAVA_DEBUG_OPTS=-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005
```

### Debugging Frontend
```bash
# Use React DevTools Chrome extension
# Browser console: F12
# Network tab for API calls
```

### Performance Testing
```bash
# Backend
JMeter, Apache Bench

# Frontend
Lighthouse, WebPageTest
```

## Version Management

Follows Semantic Versioning: MAJOR.MINOR.PATCH

- MAJOR: Breaking changes
- MINOR: New features (backwards compatible)
- PATCH: Bug fixes

## License

By contributing, you agree that your contributions will be licensed under Apache 2.0.

## Questions?

Open an issue or discuss in GitHub Discussions.

## Thank You!

Your contributions make this project better! 🙏
