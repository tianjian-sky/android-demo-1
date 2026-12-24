package com.example.demo2

import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.view.View
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.FragmentActivity
import com.example.demo2.databinding.ABinding
import com.example.demo2.ui.theme.Demo2Theme
import com.google.android.material.navigation.NavigationBarView
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.activity.viewModels

//commit {} is a Kotlin extension function provided by Fragment KTX, used to replace the lengthy beginTransaction().commit() call.
// 使用fragmentManager.commit 扩展方法 需要引入androidx.fragment.app.commit和fragment-ktx依赖.
// fragment-ktx，已经被合并入androidx.fragment:fragment
import androidx.fragment.app.commit
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


//class MainActivity : ComponentActivity() {
// 为了使用Fragment，需要FragmentManager，需要FragmentActivity

class ActivityNonConfig(index1: Int, function: () -> Unit) {
    var index = index1
}
class MainActivity : FragmentActivity() {
    private lateinit var binding: ABinding

    /**
    * 1.委托：通过 viewModels() 创造并委托给 ViewModel实例
    * 2. Activity实例化时，成员实例化（见kotlin实例化时机）
    */
    private val viewModel: MyViewModel by viewModels()
    private var index: Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        var fm = supportFragmentManager
        // ?= 安全初始化 一行代码解决必须初始化由可能为空的情况
        // 安全强制转型，解决强制转型失败后抛异常的情况
        var nonConfig: ActivityNonConfig ?= lastCustomNonConfigurationInstance as ActivityNonConfig?
        Log.d("APP CREATE", "savedInstanceState:" + (savedInstanceState != null).toString() + " nonConfig:" + (nonConfig != null).toString())
        super.onCreate(savedInstanceState)
        // SystemBarStyle 电量，wifi导航栏背景色
//        enableEdgeToEdge(SystemBarStyle.light(Color0.parseColor("#ff0000"), Color0.parseColor("#ffff00")))
//        setContent {
//            Demo2Theme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//        R.layout中的R是哪个类
//        R 是 Android 编译时自动生成的资源索引类，全名是 你的包名.R（比如 com.example.myapp.R）。它不属于任何你手写的类，而是 aapt/aapt2 在构建时根据 res/ 目录自动生成的。
//        setContentView(R.layout.a) // 引入xml
        binding = ABinding.inflate(getLayoutInflater())
        // viewmodel初始化
        val now = LocalDateTime.now()
        if (viewModel.createTime == "")  { // kotlin类成员初始化时机！！
            viewModel.createTime = "Store created at:" + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        }
        val view: View? = binding.getRoot()
        setContentView(view)
        val button = binding.button1
        val buttonBack = binding.button2
        val buttonReplace = binding.button3
        val buttonSaveBackstate = binding.button4
        val buttonRestoreBackstate = binding.button5
        val navView:BottomNavigationView = binding.nav1
        var navId = navView.getSelectedItemId()
        val navMenu = navView.menu
        var selectMenu = navMenu.findItem(navId)
        var selectMenuId = selectMenu.itemId
        var selectMenuName = selectMenu.title

        Log.d("TEST", "当前的menu:" + "id:" + navId + ";menuId:" + selectMenuId + ";name:" + selectMenuName)
        /**
         * kotlin lambda
         * kotlin object expressions
         * kotling sam
         * kotlin sam转换 https://kotlinlang.org/docs/fun-interfaces.html（用lamda语法实现SAM）
         */
        button.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                Log.d("TEST", "clicked" + index % 3)
                var frag = when (index % 3) {
                    0 -> MyFragment()
                    1 -> MyFragment2()
                    2 -> MyFragment3()
                    else -> throw Exception("unsupport fragment index")
                }
                fm.commit {
                    setReorderingAllowed(true)
                    add(R.id.fragment_container, frag)
                    addToBackStack(selectMenuId.toString())
                }

                index++
            }
        })
        buttonBack.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                Log.d("TEST", "button 2 clicked")
                fm.popBackStack()
            }
        })
        buttonReplace.setOnClickListener {
            Log.d("TEST", "replace button clicked" + index % 3)
            var frag = when (index % 3) {
                0 -> MyFragment()
                1 -> MyFragment2()
                2 -> MyFragment3()
                else -> throw Exception("unsupport fragment index")
            }
            fm.commit {
                setReorderingAllowed(true)
                replace(R.id.fragment_container, frag)
                addToBackStack(selectMenuId.toString())
            }
            index++
        }
//        val button = findViewById<Button>(R.id.btn_click)

        buttonSaveBackstate.setOnClickListener {
            Log.d("TEST", "buttonSaveBackstate clicked")
            fm.saveBackStack(selectMenuId.toString())
        }
        buttonRestoreBackstate.setOnClickListener {
            Log.d("TEST", "buttonRestoreBackstate clicked")
            fm.restoreBackStack(selectMenuId.toString())
        }
        navView.setOnItemSelectedListener(object: NavigationBarView.OnItemSelectedListener {
            override fun onNavigationItemSelected(item: MenuItem): Boolean {
                fm.saveBackStack(selectMenuId.toString())
                selectMenu = navMenu.findItem(item.itemId)
                selectMenuId = item.itemId
                selectMenuName = selectMenu.title
                fm.restoreBackStack(selectMenuId.toString())
                Log.d("TEST", "当前的menu:" + "id:" + navId + ";menuId:" + selectMenuId + ";name:" + selectMenuName)
                return true
            }
        })
        if (nonConfig != null) {
            Log.d("APP", "last non config:" + nonConfig.toString())
            if (nonConfig.index != null) {
                index = nonConfig.index
            }
        }
        if (savedInstanceState == null) {
            index = 0
            /**
             *
             * saveBackStack
             * 类似于popBackStack，只不过back stack that is saved by this method can later be restored with its state in tact.
             * 所以当config change后，如果再次调用会导致被添加的fragment隐藏
             *
             */
            fm.saveBackStack(selectMenuId.toString())

//        navView.setOnItemSelectedListener{item->
//            fm.saveBackStack(selectMenuId.toString())
//            selectMenu = navMenu.findItem(item.itemId)
//            selectMenuId = item.itemId
//            selectMenuName = selectMenu.title
//            fm.restoreBackStack(selectMenuId.toString())
//            Log.d("TEST", "当前的menu:" + "id:" + navId + ";menuId:" + selectMenuId + ";name:" + selectMenuName)
//            true
//        }
        } else {
            /**
             * config change 后 重新创建，变量态被清空
             * 如需恢复变量需事先保存
             */
            index = savedInstanceState.getInt("index");
        }
    }
    // 方法1：通过savedState保存状态
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("APP", "activity onSaveInstanceState")
        /**
         * config change 后 重新创建，变量态被清空
         * 如需恢复变量需事先保存
         */
        outState.putInt("index", index)
    }

    // 方法2：通过NonConfig保存状态
    @Deprecated("Deprecated in Java")
    override fun onRetainCustomNonConfigurationInstance(): Any {
        Log.d("APP", "activity onRetainCustomNonConfigurationInstance")
        return ActivityNonConfig(index, {})
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name   !",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Demo2Theme {
        Greeting("Android")
    }
}