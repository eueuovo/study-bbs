const $main = document.getElementById('main');
/**@type {HTMLElement[]}*/
const $error = Array.from($main.querySelectorAll(':scope > .error'));
/**@type {HTMLFormElement}*/
const $writeForm = document.forms['writeForm'];

$error.forEach(($error) => {
    /**@type {HTMLButtonElement}*/
    const $backButton = $error.querySelector(':scope > [name="back"]');
    $backButton?.addEventListener('click', () => {
        if (history.length > 1){
            //뒤로 돌아갈 수 있다면 뒤로 가기를 하겠다!
            history.back();
        } else {
            //아니면 끄겠다!
            window.close();
        }
    });
});

if ($writeForm != null){
    // region CKEditor 설정
    const {
        ClassicEditor,
        Autosave,
        Essentials,
        Paragraph,
        TextTransformation,
        LinkImage,
        Link,
        ImageBlock,
        ImageToolbar,
        BlockQuote,
        Bold,
        ImageUpload,
        ImageInsertViaUrl,
        AutoImage,
        Table,
        TableToolbar,
        Emoji,
        Mention,
        ImageTextAlternative,
        ImageCaption,
        ImageStyle,
        ImageInline,
        Italic,
        TableCaption,
        Underline,
        Strikethrough,
        FontBackgroundColor,
        FontColor,
        FontSize,
        Heading,
        Autoformat,
        HorizontalLine,
        Alignment,
        Code
    } = window.CKEDITOR;

    const LICENSE_KEY =
        'eyJhbGciOiJFUzI1NiJ9.eyJleHAiOjE3Njc4MzAzOTksImp0aSI6IjFlMGJhZGRiLTUyOGEtNDM0OC1hZWJhLTc3NTM1NGQ0Zjk2NyIsInVzYWdlRW5kcG9pbnQiOiJodHRwczovL3Byb3h5LWV2ZW50LmNrZWRpdG9yLmNvbSIsImRpc3RyaWJ1dGlvbkNoYW5uZWwiOlsiY2xvdWQiLCJkcnVwYWwiLCJzaCJdLCJ3aGl0ZUxhYmVsIjp0cnVlLCJsaWNlbnNlVHlwZSI6InRyaWFsIiwiZmVhdHVyZXMiOlsiKiJdLCJ2YyI6IjhiMDY4ZDMzIn0.WgngaaoGJnozFPz9HbM72NAPP9gAmyioC-gI3sndsgHOwKEqAvJTxOuOZ5Fp3F5BxCuhRlbj1-TlPY3TizMf-Q';

    const editorConfig = {
        toolbar: {
            items: [
                'undo',
                'redo',
                '|',
                'heading',
                '|',
                'fontSize',
                'fontColor',
                'fontBackgroundColor',
                '|',
                'bold',
                'italic',
                'underline',
                'strikethrough',
                'code',
                '|',
                'emoji',
                'horizontalLine',
                'link',
                'insertTable',
                'blockQuote',
                '|',
                'alignment'
            ],
            shouldNotGroupWhenFull: true
        },
        plugins: [
            Alignment,
            Autoformat,
            AutoImage,
            Autosave,
            BlockQuote,
            Bold,
            Code,
            Emoji,
            Essentials,
            FontBackgroundColor,
            FontColor,
            FontSize,
            Heading,
            HorizontalLine,
            ImageBlock,
            ImageCaption,
            ImageInline,
            ImageInsertViaUrl,
            ImageStyle,
            ImageTextAlternative,
            ImageToolbar,
            ImageUpload,
            Italic,
            Link,
            LinkImage,
            Mention,
            Paragraph,
            Strikethrough,
            Table,
            TableCaption,
            TableToolbar,
            TextTransformation,
            Underline
        ],
        fontSize: {
            options: [10, 12, 14, 'default', 18, 20, 22],
            supportAllValues: true
        },
        heading: {
            options: [
                {
                    model: 'paragraph',
                    title: 'Paragraph',
                    class: 'ck-heading_paragraph'
                },
                {
                    model: 'heading1',
                    view: 'h1',
                    title: 'Heading 1',
                    class: 'ck-heading_heading1'
                },
                {
                    model: 'heading2',
                    view: 'h2',
                    title: 'Heading 2',
                    class: 'ck-heading_heading2'
                },
                {
                    model: 'heading3',
                    view: 'h3',
                    title: 'Heading 3',
                    class: 'ck-heading_heading3'
                },
                {
                    model: 'heading4',
                    view: 'h4',
                    title: 'Heading 4',
                    class: 'ck-heading_heading4'
                },
                {
                    model: 'heading5',
                    view: 'h5',
                    title: 'Heading 5',
                    class: 'ck-heading_heading5'
                },
                {
                    model: 'heading6',
                    view: 'h6',
                    title: 'Heading 6',
                    class: 'ck-heading_heading6'
                }
            ]
        },
        image: {
            toolbar: ['toggleImageCaption', 'imageTextAlternative', '|', 'imageStyle:inline', 'imageStyle:wrapText', 'imageStyle:breakText']
        },
        initialData:
            '<h2>Congratulations on setting up CKEditor 5! 🎉</h2>\n<p>\n\tYou\'ve successfully created a CKEditor 5 project. This powerful text editor\n\twill enhance your application, enabling rich text editing capabilities that\n\tare customizable and easy to use.\n</p>\n<h3>What\'s next?</h3>\n<ol>\n\t<li>\n\t\t<strong>Integrate into your app</strong>: time to bring the editing into\n\t\tyour application. Take the code you created and add to your application.\n\t</li>\n\t<li>\n\t\t<strong>Explore features:</strong> Experiment with different plugins and\n\t\ttoolbar options to discover what works best for your needs.\n\t</li>\n\t<li>\n\t\t<strong>Customize your editor:</strong> Tailor the editor\'s\n\t\tconfiguration to match your application\'s style and requirements. Or\n\t\teven write your plugin!\n\t</li>\n</ol>\n<p>\n\tKeep experimenting, and don\'t hesitate to push the boundaries of what you\n\tcan achieve with CKEditor 5. Your feedback is invaluable to us as we strive\n\tto improve and evolve. Happy editing!\n</p>\n<h3>Helpful resources</h3>\n<ul>\n\t<li>📝 <a href="https://portal.ckeditor.com/checkout?plan=free">Trial sign up</a>,</li>\n\t<li>📕 <a href="https://ckeditor.com/docs/ckeditor5/latest/installation/index.html">Documentation</a>,</li>\n\t<li>⭐️ <a href="https://github.com/ckeditor/ckeditor5">GitHub</a> (star us if you can!),</li>\n\t<li>🏠 <a href="https://ckeditor.com">CKEditor Homepage</a>,</li>\n\t<li>🧑‍💻 <a href="https://ckeditor.com/ckeditor-5/demo/">CKEditor 5 Demos</a>,</li>\n</ul>\n<h3>Need help?</h3>\n<p>\n\tSee this text, but the editor is not starting up? Check the browser\'s\n\tconsole for clues and guidance. It may be related to an incorrect license\n\tkey if you use premium features or another feature-related requirement. If\n\tyou cannot make it work, file a GitHub issue, and we will help as soon as\n\tpossible!\n</p>\n',
        language: 'ko',
        licenseKey: LICENSE_KEY,
        link: {
            addTargetToExternalLinks: true,
            defaultProtocol: 'https://',
            decorators: {
                toggleDownloadable: {
                    mode: 'manual',
                    label: 'Downloadable',
                    attributes: {
                        download: 'file'
                    }
                }
            }
        },
        mention: {
            feeds: [
                {
                    marker: '@',
                    feed: [
                        /* See: https://ckeditor.com/docs/ckeditor5/latest/features/mentions.html */
                    ]
                }
            ]
        },
        placeholder: 'Type or paste your content here!',
        table: {
            contentToolbar: ['tableColumn', 'tableRow', 'mergeTableCells']
        }
    };
    // endregion
    ClassicEditor.create($writeForm['content'], editorConfig).then((editor) => window.editor = editor);

    $writeForm.addEventListener('submit', (e) => {
        e.preventDefault();
        /**@type {CustomLabelObject}*/
        const titleLabel = labelObjectMap['writeTitleLabel'];
        titleLabel.hideWarning();
        if ($writeForm['title'].value === '') {
            titleLabel.showWarning('제목을 입력해 주세요.');
            $writeForm['title'].focus();
            return;
        }
        if (!/^.{1,100}$/g.test($writeForm['title'].value)) {
            titleLabel.showWarning('올바른 제목을 입력해 주세요.');
            $writeForm['title'].focus();
            $writeForm['title'].select();
            return;
        }
        /**@type {CustomLabelObject}*/
        const contentLabel = labelObjectMap['writeContentLabel'];
        /**@type {String}*/
        const content = editor.getData();
        contentLabel.hideWarning();
/*      아래는 CKEditor 쓸 때는 작동하지 않음
        if ($writeForm['content'].value === '');
*/
        if (content.length === 0) { //CKEditor 쓸 땐 이렇게!
            contentLabel.showWarning('이메일을 입력해 주세요.');
            editor.focus();
            return;
        }
        if (!/^.{1,50000}$/g.test(content)) {
            contentLabel.showWarning('올바른 내용을 입력해 주세요.');
            editor.focus();
            return;
        }
        const xhr = new XMLHttpRequest();
        const formData = new FormData();
        formData.append('boardId', $writeForm['boardId'].value);
        formData.append('title', $writeForm['title'].value);
        formData.append('content', content);
        xhr.onreadystatechange = () => {
            if(xhr.readyState !== XMLHttpRequest.DONE){
                return;
            }
            if(xhr.status < 200 || xhr.status >= 400){
                dialog.showSimpleOk('오류', `요청을 처리하는 도중 오류가 발생하였습니다. 잠시 후 다시 시도해 주세요. (${xhr.status})`);
                return;
            }
            const response = JSON.parse(xhr.responseText);
            switch (response.result){
                case 'FAILURE':
                    dialog.showSimpleOk('경고', '알 수 없는 이유로 게시글을 작성하지 못하였습니다. 잠시 후 다시 시도해 주세요.');
                    break;
                case 'FAILURE_SESSION':
                    dialog.showSimpleYesNo('경고', '세션이 만료되었습니다. 지금 로그인하러 이동할까요?', {
                        yesButtonOnclick: () => window.open('/user/login', '_blank').focus() //js로 새 탭에서 새 페이지를 열기 위함
                    });
                    break;
                case 'SUCCESS':
                    //성공 시 응답값은 {result: 'SUCCESS', id: 7} 과 같다. 여기서 id는 방금 작성한 게시글의 식별자(AUTO_INCREMENT에 의해 자동 생성됨)
                    location.href = `/article/?id=${response.id}`;
                    break;
                default:
                    dialog.showSimpleOk('경고', `서버가 알 수 없는 응답을 반환하였습니다. 잠시 후 다시 시도해 주세요. (${response.result})`);
            }
        };
        xhr.open('POST', '/article/');
        xhr.send(formData);
    });
}