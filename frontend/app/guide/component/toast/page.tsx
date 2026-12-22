"use client"

import Button from "@/shared/components/Button/Button"
import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"
import useToast from "@/shared/components/Toast/hooks/useToast"

const basicCode = `const { showToast } = useToast()

<Button text="토스트 띄우기" onClick={() => showToast("문의가 접수되었습니다.")} />`

const Page = () => {
  const { showToast } = useToast();

  return (
    <div className="content">
      <Title
        title="Toast"
        desc="작업 결과를 잠깐 보여 주고 3초 뒤에 사라집니다. ToastProvider 안에서만 쓸 수 있습니다."
      />

      <GuideBox
        title="기본"
        desc="버튼을 누르면 화면 아래에 나타납니다."
        code={basicCode}
        collapsible
      >
        <Button text="토스트 띄우기" onClick={() => showToast("문의가 접수되었습니다.")} />
      </GuideBox>
    </div>
  )
}
export default Page
